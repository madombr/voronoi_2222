import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class PictureCanvas extends ScaleCanvas implements MouseListener, MouseMotionListener, KeyListener {
    Manager M;
    Point JX;
    boolean DRAG;
	boolean DRAG2;


	public Lattice myLattice;
	public WallpaperGroup activeGroup;

	public List<Orbit> orbits;

	


	public Orbit orbit1;
	//second point
	public Orbit orbit2;
	public Voronoi voronoiGen;

	public Orbit orbit3;

	public Complex point1;
	public Complex point2;

	public Complex fractional2;
	public Complex fractional1;

	public List<Complex> points;
	public List<Complex> fractionals;

	public int number;



    public PictureCanvas() {
		addMouseListener(this);
		addMouseMotionListener(this);
		addKeyListener(this);
		setScales(300,300,200);	
		DRAG=false;

		//initialize the squad
		activeGroup = new Group2222();
		myLattice = activeGroup.generateValidLattice(new Complex(0.25,1.0));

		int number = 9;

		orbits = new ArrayList<>();
		for(int i=0; i<number+1;i++){
			orbits.add(new Orbit(Math.random(), Math.random(),randomColor()));
		}
		for(Orbit o: orbits){
			o.calculateOrbit(activeGroup);
		}
		



		orbit1 = new Orbit(Math.random(), Math.random(),randomColor());
		orbit1.calculateOrbit(activeGroup);
		

		//point 2
		
		//orbit2 = new Orbit(Math.random(), Math.random());
		//orbit2.calculateOrbit(activeGroup);


		//orbit3 = new Orbit(Math.random(),Math.random());
		//orbit3.calculateOrbit(activeGroup);
		voronoiGen = new Voronoi();



		//code the bounding for the voronoi diagram


		


	}

	//random color generator

	public Color randomColor(){
		float red = (float)(Math.random());
		float green = (float)(Math.random());
		float blue =(float)(Math.random());
		return new Color(red,green,blue);
	}


	public void adjust(int num){
		if(num<number){
			
			for(int j = orbits.size()-1; j>num; j--){
				orbits.remove(j);
			}
			number = num;
			
		}else if(num>number){
			for(int j = number+1; j<num; j++){
				orbits.add(new Orbit(Math.random(),Math.random(),randomColor()));
			}
			number = num;
		}
		number=num;
	}

    /*****start drawing routines*********/
    
   public void paint(Graphics g2){
	
	//bounding box
	
	double uMin = -2.0;
	double uMax = 2.0;
	double vMax = 2.0;
	double vMin = -2.0;

	Path2D.Double boundingBox = new Path2D.Double();
	Complex swCorner = myLattice.toCartesian(new Complex(uMin,vMin));
	Complex seCorner = myLattice.toCartesian(new Complex(uMax,vMin));
	Complex nwCorner = myLattice.toCartesian(new Complex(uMin,vMax));
	Complex neCorner = myLattice.toCartesian(new Complex(uMax,vMax));

	boundingBox.moveTo(swCorner.x,swCorner.y);
	boundingBox.lineTo(seCorner.x,seCorner.y);
	boundingBox.lineTo(neCorner.x,neCorner.y);
	boundingBox.lineTo(nwCorner.x,nwCorner.y);
	boundingBox.closePath();
	

	Graphics2D g=(Graphics2D) g2;
	g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
	
	
	adjust(M.C.S.val);
	drawSource(g,boundingBox);
	if (M != null && M.P != null) {
        M.P.repaint();
    }
	}

    public List<Complex> masterFarmer(){
		List<Complex> allPoints = new ArrayList<>();

		for(int gridU = -2; gridU <=2; gridU++){
			for (int gridV = -2; gridV <=2; gridV++){
				
				for(Orbit o: orbits){
					for(Complex fracPoint: o.activeOrbit){
						double shiftedU = fracPoint.x+gridU;
						double shiftedV = fracPoint.y+gridV;
						Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
						allPoints.add(cartPoint);
					}
				}
				for(Complex fracPoint: orbit1.activeOrbit){
					double shiftedU = fracPoint.x+gridU;
					double shiftedV = fracPoint.y+gridV;
					Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
					allPoints.add(cartPoint);
				}
				
				
				/*for(Complex fracPoint : orbit1.activeOrbit) {
					double shiftedU = fracPoint.x + gridU;
					double shiftedV = fracPoint.y + gridV;
					Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
					allPoints.add(cartPoint);
				}
				for(Complex fracPoint : orbit2.activeOrbit) {
					double shiftedU = fracPoint.x + gridU;
					double shiftedV = fracPoint.y + gridV;
					Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
					allPoints.add(cartPoint);
				}
				for(Complex fracPoint : orbit3.activeOrbit) {
					double shiftedU = fracPoint.x + gridU;
					double shiftedV = fracPoint.y + gridV;
					Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
					allPoints.add(cartPoint);
				}*/
			}
		}
		return allPoints;
	}


	/*public List<Complex> farmer(){
		List<Complex> allPoints = new ArrayList<>();

		if (orbit1 == null || orbit1.activeOrbit == null){return allPoints;}

		for(int gridU = -3; gridU <=3; gridU++){
			for (int gridV = -3; gridV <=3; gridV++){
				for(Complex fracPoint : orbit1.activeOrbit) {
					double shiftedU = fracPoint.x + gridU;
					double shiftedV = fracPoint.y + gridV;
					Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
					allPoints.add(cartPoint);
				}
			}
		}
		return allPoints;
	}*/


	/*public List<Complex> farmer2(){
		List<Complex> morePoints = new ArrayList<>();
		
		
		for(int gridU = -3; gridU <=3; gridU++){
			for (int gridV = -3; gridV <=3; gridV++){
				for(Complex fracPoint : orbit2.activeOrbit) {
					double shiftedU = fracPoint.x + gridU;
					double shiftedV = fracPoint.y + gridV;
					Complex cartPoint = myLattice.toCartesian(new Complex(shiftedU,shiftedV));
					morePoints.add(cartPoint);
				}
			}
		}
		return morePoints;
	}*/

	//draws lattice first
	public void drawLattice(Graphics2D g){
		
        //draw lattices
        g.setColor(new Color(100,100,100));
        for(int gridU = -3; gridU <= 3; gridU++) {
            for(int gridV= -3; gridV <= 3; gridV++) {
                Path2D.Double domainShape = myLattice.getBoundary(gridU,gridV);
				g.setColor(Color.LIGHT_GRAY);
				g.fill(domainShape);
				g.setColor(Color.BLACK);
				g.draw(domainShape);
            }
        }

        
	}

	//draws orbit of point, based on position of mouse

	public void drawOrbit(Graphics2D g, List<Complex> points){
		g.setColor(Color.WHITE);
        double radius = 0.02;
        for (Complex p : points) {
            Ellipse2D.Double dot = new Ellipse2D.Double(
                p.x - radius, p.y - radius, radius * 2, radius * 2
            );
            g.fill(dot);
        }

	}

	//draws voronoi diagram

	public void drawVoronoi(Graphics2D g,Complex p, List<Complex> farm,Color C){

		
		Cell cell = new Cell(p, voronoiGen.generate(p,farm));
		cell.draw(g,C);
		Cell invertedCell = cell.inversion(cell);
		for(int i=-3; i<4; i++){
			for(int j=-3; j<4; j++){
				Complex shift = new Complex(i,j);
				Complex totalShift = myLattice.toCartesian(shift);
				Cell translation = cell.translate(cell,totalShift.x,totalShift.y);
				translation.draw(g,C);

				Cell invertedTranslation = cell.translate(invertedCell,totalShift.x,totalShift.y);
				invertedTranslation.draw(g,C);
			}
		}
		
		
		/*Complex point = points.get(0);
		Cell cell = new Cell(point,voronoiGen.generate(point,points));
		cell.draw(g);*/
	}


	public void drawSource(Graphics2D g, Path2D.Double p){
		
		//updates lattice parameter
		Complex live = M.Y.SOURCE;
		myLattice = activeGroup.generateValidLattice(live);
		for(Orbit o:orbits){
			o.calculateOrbit(activeGroup);
		}
		

		//setup the transform
        AffineTransform mathtoPixels = new AffineTransform(A[0]);
        mathtoPixels.concatenate(A[1]);

        //
        g.setTransform(mathtoPixels);

        //more math
        g.setStroke(new BasicStroke(0.02f));


		g.setClip(p);




		List<Complex> allPoints = masterFarmer();

		for(Orbit o: orbits){
			Complex realPoint = myLattice.toCartesian(o.seedPoint);
			drawVoronoi(g,realPoint,allPoints,o.color);
		}
		Complex realPointMove = myLattice.toCartesian(orbit1.seedPoint);
		drawVoronoi(g,realPointMove,allPoints,orbit1.color);
		

		drawOrbit(g,allPoints);
		//drawOrbit(g,allPoints);
		
		
		//drawVoronoi(g,points2,allPoints,Color.green);
		//drawOrbit(g,points2);
	}

    

    

    public void mouseClicked(MouseEvent e) {
      MouseData J=MouseData.process(e);
      int mode=J.mode;
	if(mode!=2) {
	   doScale(e,M);
	}
	if(mode==2) {
           doScale2(e,M);
	}
	repaint();
    }


    public void doMouseClick(int mode) {

	if((mode==0)||(mode==2)) {
	    doScale(mode+1,JX);
	}
	if(mode==1) {
	    doScale2(mode+1,JX);
	}
	repaint();
    }

     public void mouseMoved(MouseEvent e) {	
          MouseData J=MouseData.process(e);
	  JX=new Point(J.X);
	  if(DRAG==true) {
            doScale2(0,JX);
			Point mousePoint = e.getPoint();
			Complex mathClick = unTransform(mousePoint);
			SOURCE=new Complex(mathClick);
			Complex rawFrac = myLattice.toFractional(new Complex(mathClick.x,mathClick.y));

			double wrappedU = rawFrac.x - Math.floor(rawFrac.x);
			double wrappedV = rawFrac.y - Math.floor(rawFrac.y);
			
			Complex newLocation = new Complex(wrappedU,wrappedV);

			orbit1.seedPoint = newLocation;
			orbit1.calculateOrbit(activeGroup);
    
	  }
	  /*if(DRAG2==true){
			Point mousePoint = e.getPoint();
			Complex mathClick = unTransform(mousePoint);
			Complex rawFrac = myLattice.toFractional(new Complex(mathClick.x,mathClick.y));

			double wrappedU = rawFrac.x - Math.floor(rawFrac.x);
			double wrappedV = rawFrac.y - Math.floor(rawFrac.y);


			
			 
			
			Complex newLocation = new Complex(wrappedU,wrappedV);

			orbit2.seedPoint = newLocation;
			points.set(1,myLattice.toCartesian(newLocation));
			orbit2.calculateOrbit(activeGroup);
            
	  }*/
	  M.repaint();
     }


	 public void doJunk(Complex z) {
		z.print();
	 }

    public void mousePressed(MouseEvent e) {
	MouseData J=MouseData.process(e);
    }

     public void mouseReleased(MouseEvent e) {
     }

     public void mouseExited(MouseEvent e) {}   
     
     public void mouseEntered(MouseEvent e) {
	 requestFocus();
     } 

     public void mouseDragged(MouseEvent e) {
	MouseData J=MouseData.process(e);
	int mode=J.mode;
	if(mode==2) {
           doScale2(e,M);
	}
	repaint();
     }

    public void keyPressed(KeyEvent e) {
	int test=-100;
	char ch=e.getKeyChar();



	
	if(ch=='z') test=0;   //zoom in
	if(ch=='x') {
            test=1; 
	    DRAG=true;
	}   
	if(ch=='c') test=2;   //zoom out
	if(ch =='y'){
		DRAG2=true;
	}



	
	if(ch=='b') test=0;   //zoom in
	if(ch=='n') {
            test=1; 
	    DRAG=true;
	}   
	if(ch=='m') test=2;   //zoom out




	
	doMouseClick(test);


	
    }


    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {
	DRAG=false;
	DRAG2=false;
    }

}


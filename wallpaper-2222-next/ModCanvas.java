import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
//these imports come from prof. schwartz's control canvas file

//Adam's very own hand-built mod canvas

public class ModCanvas extends ScaleCanvas implements MouseListener, MouseMotionListener, KeyListener{

    Manager M;
    boolean DRAG;
    Complex SOURCE;
    
    //required to communicate with other things

    //imported from picturecanvas
    public ModCanvas(){
        addMouseListener(this);
	    addMouseMotionListener(this);
	    addKeyListener(this);
	    setScales(200,800,200);	
	    DRAG=false;
        SOURCE = new Complex(0,1);
    }



    public void paint(Graphics g2){
        Graphics2D g=(Graphics2D) g2;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(5f));
        g.setColor(Color.LIGHT_GRAY);
        grid(g);
        drawOutline(g);
        SOURCE = coerce(SOURCE);
        fillPoint(g,SOURCE,0.05,Color.yellow,50);
        try{M.P.repaint();}catch(Exception e){}
    }   


    //this method draws the outline of the canvas. four main lines.
    public void drawOutline(Graphics2D g){
        boundaryLeft(g);
        boundaryRight(g);
        boundaryBelow(g);

    }

    public void drawBg(Graphics2D g) {
       g.setColor(Color.YELLOW);
       g.fillRect(0,0,40,40);
   }

    //this method restrict the mouse if it dwindles left of x= -0.5
    public void boundaryLeft(Graphics2D g){
        Path2D.Double left = new Path2D.Double();

        left.moveTo(-0.5,-10.0);
        left.lineTo(-0.5,10.0);
        left.closePath();
        left = transform(left);
        g.setColor(Color.GREEN);
        g.draw(left);

    }

    //this method restricts the mouse if it dwindles right of x=0.5
    public void boundaryRight(Graphics2D g){
        Path2D.Double right = new Path2D.Double();

        right.moveTo(0.5,-20.0);
        right.lineTo(0.5,20.0);
        right.closePath();
        right = transform(right);
        g.setColor(Color.BLUE);
        g.draw(right);
    }

    public void boundaryBelow(Graphics2D g){
        
        Complex[] circle= new Complex[181];
        for(int i = 0; i<181; i++){
            Complex bruh = new Complex(Math.cos(i*Math.PI/180.0),Math.sin(i*Math.PI/180.0));
            circle[i] = bruh;
        }

        PolygonWrapper thing = new PolygonWrapper(181,circle);
        Path2D.Double drawThis = thing.toPath();
        drawThis = transform(drawThis);
        g.setColor(Color.MAGENTA);
        g.draw(drawThis);
        g.setColor(Color.BLACK);
        g.fill(drawThis);
        
    }

    public void grid(Graphics2D g){
        for(int i=-5;i<6;i++){
            Path2D.Double gridLineY = new Path2D.Double();
            gridLineY.moveTo(i/10.0,0);
            gridLineY.lineTo(i/10.0,10);
            gridLineY.closePath();
            gridLineY = transform(gridLineY);
            g.draw(gridLineY);
        }

        for(int j = 0;j<51; j++){
            Path2D.Double gridLineX = new Path2D.Double();
            gridLineX.moveTo(-0.5,j/10.0);
            gridLineX.lineTo(0.5,j/10.0);
            gridLineX.closePath();
            gridLineX = transform(gridLineX);
            g.draw(gridLineX);
        }
    }

    public Complex coerce(Complex z){
        double b = Math.sqrt(3)/2.0;
        double norm = z.norm();
        double x = z.x;
        double y = z.y;
        if(z.x<=-0.5){
            x = -0.5;
        } else if(z.x>= 0.5){
            x = 0.5;
        }
        if(z.y<=b){
            y= b;
        }
        if(z.norm()<=1.0){
            y = z.y/norm;
        }
        
        return new Complex(x,y); 
    }


    public void mouseClicked(MouseEvent e) { 
        MouseData J=MouseData.process(e);
        
        repaint();
    }


    public void mouseMoved(MouseEvent e){
        MouseData J = MouseData.process(e);
	    if(DRAG==true) {
            SOURCE = unTransform(J.X);
	    }
	    repaint();
    }

    public void keyTyped(KeyEvent e){

    }

    public void keyPressed(KeyEvent e){
        char c = e.getKeyChar();

        if(c == 'z'){
            DRAG=true;
        }
    }

    public void keyReleased(KeyEvent e) {
	    DRAG=false;
    }

}
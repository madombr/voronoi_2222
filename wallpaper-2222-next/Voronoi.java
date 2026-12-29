import java.util.ArrayList;
import java.util.List;



public class Voronoi{

    Manager M;
    

    private List<Complex> perimeter(Complex orbitPoint, List<Complex> points,double bound){
        List<Complex> nearbyPoints = new ArrayList<>();
        for(Complex p: points){
            if(Complex.dist(orbitPoint,p) <= 3*bound){
                nearbyPoints.add(p);
            }
        }
        return nearbyPoints;
    }

    
    //check if any points inside 

    //adam handwritten

    private boolean clean(Vertex v, List<Complex> points){

        if(v == null){
            return false;
        }
        for(Complex p:points){
            

            
            if(v.p1.equals(p) || v.p2.equals(p) || v.p3.equals(p)){
                continue;
            }
            

            if(Complex.dist(p,v.location)< v.radius-1e-2){
                return false;
            }
        }
        return true;
    }

    //handwritten order method

    
    private List<Vertex> order(List <Vertex> unordered){
        unordered.sort(new VertexComparator());
        return unordered;
    }
    

    private Vertex circle(Complex p1, Complex p2, Complex p3){
        
        Complex ijMid = Complex.plus(p1, p2).scale(0.5);
        Complex kjMid = Complex.plus(p2, p3).scale(0.5);


        double ijSlope = 0.0;
        double kjSlope = 0.0;
        boolean ijVert = false;
        boolean kjVert = false;

        //vertical line case, lines up with xcenter
        if(Math.abs(p2.y-p1.y)<0.01){
            ijVert = true;
        }else{
            ijSlope = (p1.x-p2.x) / (p2.y-p1.y);
        }
        

        //vertical line case, so lines up with xcenter
        if(Math.abs(p2.y-p3.y)<0.01){
            kjVert = true;
        }else{
            kjSlope = (p3.x-p2.x) / (p2.y-p3.y);
        }
        
        //check if weird conditions


        //if this value is 0, then bisectors are parallel, so we ignore this combination of points.
        if ((ijVert && kjVert) || (!ijVert && !kjVert && Math.abs(kjSlope - ijSlope) < 0.01)) {
            return null;
        }

        double xcenter;
        double ycenter;

        if(ijVert){
            xcenter = ijMid.x;
            ycenter = kjSlope * (xcenter -kjMid.x) + kjMid.y;
        }else if (kjVert) {
            xcenter = kjMid.x;
            ycenter = ijSlope * (xcenter - ijMid.x) + ijMid.y;
        }else{
            //standard intersection calculation

            xcenter = (ijMid.y - kjMid.y + kjMid.x * kjSlope - ijMid.x*ijSlope) / (kjSlope - ijSlope);
            ycenter = ijSlope * (xcenter -ijMid.x) + ijMid.y;
        }


        Complex center = new Complex(xcenter,ycenter);
        Complex length2 = Complex.minus(p1, center);
        double radius = length2.norm();

        return new Vertex(center,radius,p1,p2,p3);

    }

    //this set generates the Voronoi vertices corresponding to the cell of one point.
    public List<Vertex> generate(Complex orbitPoint,List<Complex> otherPoints){
        
        List<Complex> points = otherPoints;
        //List<Complex> points = perimeter(orbitPoint,otherPoints,5.0);
        
        List<Vertex> cellVertices = new ArrayList<>();
        List<Vertex> orderedCellVertices;

        for(int i = 0; i<points.size(); i++){
            Complex wi = points.get(i);
            
            if(wi.equals(orbitPoint)){
                continue;
            }

            for(int j = i+1; j<points.size(); j++){
                Complex wj = points.get(j);
                
                if(wj.equals(orbitPoint)){
                    continue;
                }

                Vertex test = circle(orbitPoint, wi, wj);

                if(clean(test, otherPoints)){
                    cellVertices.add(test);
                }
            }
        }
        
        orderedCellVertices = order(cellVertices);
        return orderedCellVertices;
    }


    
}
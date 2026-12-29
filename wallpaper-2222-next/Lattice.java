import java.awt.geom.Path2D;

public class Lattice{
    public Complex v1;
    public Complex v2;

    public Lattice(Complex z){
        this.v1 = new Complex(1.0,0.0);
        this.v2 = z;
    }

    //converts from cartesian to fractional. rewritten to intake complex input;
    public Complex toCartesian(Complex z){
        double u = (z.x * v1.x) + (z.y * v2.x);
        double v = (z.x * v1.y) + (z.y * v2.y);
        return new Complex(u,v);
        
    }

    //converts from fractional to cartesian. rewritten to intake complex input
    public Complex toFractional(Complex z){
        double a = v1.x;
        double b = v1.y;
        double c = v2.x;
        double d = v2.y;

        double det = (a * d) - (b * c);

        if(Math.abs(det)<0.00001){
            throw new ArithmeticException("Basis vectors cannot be parallel.");
        }

        double u = (z.x * d - z.y * c)/det;
        double v = (-1*z.x*b + z.y * a)/det;

        return new Complex(u,v);
    }

    public Path2D.Double getBoundary(int gridU, int gridV){
        
        //think of boundary as a robot which only knows how to draw.
        Path2D.Double boundary = new Path2D.Double();

        //draw corners


        Complex corner1 = toCartesian(new Complex(gridU,gridV));
        Complex corner2 = toCartesian(new Complex(gridU+1.0,gridV));
        Complex corner3 = toCartesian(new Complex(gridU+1.0,gridV+1.0));
        Complex corner4 = toCartesian(new Complex(gridU, gridV+1.0));

        
        boundary.moveTo(corner1.x,corner1.y);
        boundary.lineTo(corner2.x,corner2.y);
        boundary.lineTo(corner3.x,corner3.y);
        boundary.lineTo(corner4.x,corner4.y);
        boundary.closePath();
        

        return boundary;
    }
}
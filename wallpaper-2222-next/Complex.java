
/*This class does the basic arithmetic of complex numbers */

public class Complex {
    double x,y;
    
    public Complex() {
        this.x=0.0;
        this.y=0.0;
    } 
    
    public Complex(double x,double y) {
        this.x=x;
        this.y=y;
    }
    
    public Complex(Complex z) {
        this.x=z.x;
        this.y=z.y;
    }

    public static Complex plus(Complex z1,Complex z2) {
        return new Complex(z1.x+z2.x, z1.y+z2.y);
    }

    public static Complex minus(Complex z1,Complex z2) {
        return new Complex(z1.x-z2.x, z1.y-z2.y);
    }
    

    public static Complex times(Complex z1,Complex z2) {
        return new Complex(z1.x*z2.x-z1.y*z2.y,
        z1.x*z2.y+z1.y*z2.x);
    }

    public static Complex divide(Complex z1,Complex z2) {
        return times(z1,z2.inverse());
    }
    
    public static Complex conjugate(Complex z) {
        return new Complex(z.x,-z.y);
    }
    
    public double norm() {
        return Math.sqrt(x*x+y*y);
    }

    public static double dist(Complex a,Complex b) {
	Complex c=minus(a,b);
	return c.norm();
    }

    
    public double norm2() {
        return x*x+y*y;
    }

    public Complex unit() {
        double d=norm();
        return new Complex(x/d,y/d);
    }

    public Complex inverse() {
        double d=x*x+y*y;
        return new Complex(x/d,-y/d);
    }
    
    public Complex conjugate() {
        return new Complex(x,-y);
    }
    
    public double arg(){
        return Math.atan2(y,x);
    }

    //this was missing in the OG complex class, needed to code this in.
    public Complex scale(double t){
        return new Complex (this.x * t, this.y * t);
    }

    public void print() {
	System.out.println("Complex: "+this.x+" "+this.y);
    }

    public boolean equals(Complex z){
        if(this.x==z.x && this.y == z.y){
            return true;
        }else{
            return false;
        }
    }
}


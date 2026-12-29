import java.util.ArrayList;
import java.util.List;

public class Group2222 implements WallpaperGroup{
    @Override
    public List<Complex> generateOrbit(Complex z){
        List<Complex> orbit = new ArrayList<>();

        //2222 is 4 rotation points of order 2. 

        //remember everything is done in v1,v2 coordinates

        orbit.add(z);

        //rotate through (0,0)
        orbit.add(z.scale(-1.0));

        //rotate though (1,0)
        //orbit.add(new Complex(2.0-z.x,-z.y));

        //rotate through (1,1)

        //orbit.add(new Complex(2.0-z.x,2.0-z.y));


        //rotate through (0,1)
        //orbit.add(new Complex(-z.x,2.0-z.y));


        return orbit;
    }

    @Override
    public Lattice generateValidLattice(Complex z){
        //no restrictions on the lattice

        
        if(z.x==0 && z.y==0){
            return new Lattice(new Complex(0.25,1.0));
        }

        return new Lattice(z);
    }


}
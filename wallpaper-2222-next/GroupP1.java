import java.util.ArrayList;
import java.util.List;

public class GroupP1 implements WallpaperGroup{
    @Override
    public List<Complex> generateOrbit(Complex z){
        List<Complex> orbit = new ArrayList<>();

        //p1 is simply translations

        orbit.add(z);

        return orbit;
    }

    @Override
    public Lattice generateValidLattice(Complex z){
        //no restrictions on the lattice

        return new Lattice(z);
    }


}


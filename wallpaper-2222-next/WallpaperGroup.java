import java.util.List;

public interface WallpaperGroup {
	
	List<Complex> generateOrbit(Complex z);
	//test the lattice to make sure its good
	Lattice generateValidLattice(Complex z);
}
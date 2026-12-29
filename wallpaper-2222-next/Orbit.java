import java.util.ArrayList;
import java.util.List;
import java.awt.Color;

//why can't we just hardcode this somewhere into the program? since eventually, I want the foundation to be able to swtch between groups.

public class Orbit{
    public Complex seedPoint;
    public List<Complex> activeOrbit;
    public Color color;

    public Orbit(double startU, double startV, Color color) {
        this.seedPoint = new Complex(startU,startV);
        this.activeOrbit = new ArrayList<>();
        this.color = color;

    }

    public void calculateOrbit(WallpaperGroup group) {
        this.activeOrbit = group.generateOrbit(new Complex(seedPoint));
    }

}


public class Manager  {
    PictureCanvas P;
    ControlCanvas C;
    Voronoi V;
    ModCanvas Y;
    public Manager() {}


    public void repaint() {
        if (P != null) P.repaint();
        if (Y != null) Y.repaint();
    }

}



    


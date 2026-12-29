import java.awt.*;

public class Main extends Panel {
    PopupPictureCanvas PP;
    Manager M;
    ControlCanvas C;
    Voronoi V;

    ModCanvas Y;
    PopupModCanvas YY;

    public static void main(String[] args) {
        Main a = new Main();
        Frame F = new Frame("prototype");

        a.setBackground(Color.black);
        a.init();
        F.add(a);
        F.pack();
        F.addWindowListener(new WinList(F));
        F.setVisible(true);
    }

    public void init() {
    
        M = new Manager();
        V = new Voronoi();

        C = new ControlCanvas();
        C.setSize(400,400);

        YY = new PopupModCanvas();
        PP = new PopupPictureCanvas();
        
        M.C = C;
        C.M = M;
        
        //launch modcanvas
        
        YY.Y.setSize(400,800);
        M.Y=YY.Y;
        YY.Y.M = M;
        
        
        
        M.P = PP.P;
        PP.P.M = M;

        //connect voronoi so I can scrape 
        M.V = PP.P.voronoiGen;
        PP.P.voronoiGen.M = M;

        add(C);
        
    }
}

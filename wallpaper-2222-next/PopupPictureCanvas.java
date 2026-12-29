import java.awt.*;

public class PopupPictureCanvas extends PopupPanel {
    PictureCanvas P;

    public PopupPictureCanvas() {
        super("Picture Window", 600,600);
        P=new PictureCanvas();
        P.setSize(600,600);
        add(P);
        P.setBackground(Color.black);
        setVisible(true);
        F.setSize(600,600);
    }

    public void resized(int w, int h){
	try {P.setSize(w,h);}
	catch(Exception e) {}
    }
    
}

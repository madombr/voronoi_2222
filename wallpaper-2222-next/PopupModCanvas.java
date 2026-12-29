import java.awt.*;

//popup window derived from prof. schwartz's popuppicturecanvas;

public class PopupModCanvas extends PopupPanel{
    ModCanvas Y;
    //use y because it is not x or m

    public PopupModCanvas(){
        super("The Mod Canvas!", 400,800);
        Y = new ModCanvas();
        Y.setSize(400,800);
        add(Y);
        Y.setBackground(Color.black);
        setVisible(true);
        Y.setSize(400,800);
    }

    public void resized(int w,int h){
        try {Y.setSize(w,h);}
        catch(Exception e) {}
    }
}

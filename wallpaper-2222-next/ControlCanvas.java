import java.awt.*;
import java.awt.event.*;


//not being used now, would be nice to eventually use this to switch between wallpaper groups.

public class ControlCanvas extends ScaleCanvas implements MouseListener, MouseMotionListener {
    Manager M;
    SelectColor CS;
    SelectInteger S,BOB;
    ControlPanelColor DISPLAY;

     public ControlCanvas() {
	 addMouseListener(this);
	 addMouseMotionListener(this);
	 CS=new SelectColor(M,0,348,399,50);
	 S=new SelectInteger(5,5,40,20,10,1,50,1);
	 
	 setPanels();
     }

   public void paint(Graphics g2) {
      Graphics2D g=(Graphics2D) g2;
      g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      drawBG(g);
      drawControls(g);
   }

    
    public void setPanels() {

       Color[] C0={new Color(100,150,255),
                   Color.white,
                   Color.white,
                   Color.black,
                   Color.white};

       String[] RichString={"backg","shape","disk","options"};
       int[] RichState={1,0,0};
       Color[] RichColor={Color.black,Color.blue,Color.white};
       DISPLAY=new ControlPanelColor(C0,RichString,RichState,3,RichColor);

    }
    

    public void drawBG(Graphics2D g) {
	g.setColor(new Color(50,100,140));
      g.fillRect(0,0,getWidth(),getHeight()); 
    }
    
    public void drawControls(Graphics2D g) { 
      CS.render(g);
      S.render(g,Color.red,Color.blue,Color.white);
      
      DISPLAY.render(g,0,100,100);
    }
    
    public void mouseClicked(MouseEvent e) {
        CS.process(e); 
        MouseData J=MouseData.process(e);
	S.modify(J.X);
	DISPLAY.process(J.X,CS.C);
	repaint();
	M.P.repaint();
    }

    public void mousePressed(MouseEvent e) {}
     public void mouseReleased(MouseEvent e) {}
     public void mouseEntered(MouseEvent e) {}
     public void mouseExited(MouseEvent e) {}   
     public void mouseMoved(MouseEvent e) {}    
     public void mouseDragged(MouseEvent e) {
        CS.process(e); 
        MouseData J=MouseData.process(e);
	repaint();
	M.P.repaint();
     } 

}


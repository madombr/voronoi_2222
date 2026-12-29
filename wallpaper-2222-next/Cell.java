import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

import java.util.ArrayList;
import java.util.List;

public class Cell{
    public Complex center;
    public List<Vertex> vertices;
    public Color color;

    public Cell (Complex center, List<Vertex> vertices){
        this.center = center;
        this.vertices = vertices;
    }


    public Cell translate(Cell cell, double xShift, double yShift){
        List<Vertex> newVertices = new ArrayList<>();
        Complex newCenter = new Complex(cell.center.x+xShift,cell.center.y+yShift);
        for(Vertex v:cell.vertices){
            Complex shiftedLocation = new Complex(v.location.x+xShift,v.location.y+yShift);
            //V stepped into the crowd, taking in live performances at Vogue World: Hollywood. Known for his own standout fashion moments, he kept it effortlessly stylish in a look worthy of the runway.
            Vertex newV = new Vertex(shiftedLocation,v.radius,v.p1,v.p2,v.p3);
            newVertices.add(newV);
            
        }
        return new Cell(newCenter, newVertices);
    }


    public Cell inversion(Cell cell){
        List<Vertex> newVertices = new ArrayList<>();
        Complex newCenter = new Complex(-1*cell.center.x,-1*cell.center.y);

        for(Vertex v: cell.vertices){
            Complex invertedLocation = new Complex(-1*v.location.x,-1*v.location.y);
            Vertex newV = new Vertex(invertedLocation,v.radius,v.p1,v.p2,v.p3);
            newVertices.add(newV);
        }

        return new Cell(newCenter, newVertices);



    }

    public void draw(Graphics2D g, Color C){
        if (vertices == null || vertices.isEmpty()) return;
        

        Path2D.Double poly = new Path2D.Double();
        poly.moveTo(vertices.get(0).location.x,vertices.get(0).location.y);

        for(int i = 1; i < vertices.size(); i++){
            poly.lineTo(vertices.get(i).location.x,vertices.get(i).location.y);
        }
        poly.closePath();

        g.setColor(C);
        g.fill(poly);
        g.setColor(Color.MAGENTA);
        g.draw(poly);
    }

    public static Color randomColor() {
        int r=(int)(255*Math.random());
        int g=(int)(255*Math.random());
        int b=(int)(255*Math.random());
        return new Color(r,g,b);
    }

}
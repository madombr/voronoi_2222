import java.util.Comparator;

public class VertexComparator implements Comparator<Vertex>{

    //override existing sort method
    @Override

    public int compare(Vertex v1, Vertex v2){
        Complex d1 = Complex.minus(v1.location, v1.p1);
        Complex d2 = Complex.minus(v2.location, v2.p1);
        int angleCompare = Double.compare(d1.arg(), d2.arg());
        return angleCompare;
    }
}
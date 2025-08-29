
import java.util.ArrayList;
import java.util.Scanner;

public class Degree {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        int n = sc.nextInt();
        int m = sc.nextInt();
        Vertex[] vertice = readGraph(n, m);
        for (int i = 1; i < vertice.length; i++) {
            sb.append(vertice[i].neighbor.size()).append(" ");
        }
        System.out.println(sb);
    }

    public static Vertex[] readGraph(int n, int m) {
        Vertex[] vertices = new Vertex[n + 1];
        for (int i = 1; i <= n; i++) {
            vertices[i] = new Vertex(i);
        }
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            Vertex uVertex = vertices[u];
            Vertex vVertex = vertices[v];
            vertices[u].addNeighBor(vVertex);
            vertices[v].addNeighBor(uVertex);
        }
        return vertices;

    }

    public static class Vertex {
        int id;
        ArrayList<Vertex> neighbor = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void addNeighBor(Vertex vertex) {
            this.neighbor.add(vertex);
        }
    }

}

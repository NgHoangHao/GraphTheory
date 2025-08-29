import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class FolderTree {
    static Scanner sc = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int n=sc.nextInt();
        HashMap<String,Vertex>map= readGraph(n);
        String root=sc.next();
        int level=0;
        dfs(map.get(root),level);
        System.out.println(sb);
    }

    public static HashMap<String, Vertex> readGraph(int n) {
        HashMap<String, Vertex> map = new HashMap<>();
        for (int i = 0; i < n - 1; i++) {
            String u = sc.next();
            Vertex uu = map.get(u);
            if (uu == null) {
                uu = new Vertex(u);
                map.put(u, uu);
            }
            String v = sc.next();
            Vertex vv = map.get(v);
            if (vv == null) {
                vv = new Vertex(v);
                map.put(v, vv);
            }
            uu.addNeighbor(vv);
            vv.addNeighbor(uu);
        }
        for(Vertex e:map.values()){
            e.neighbor.sort((v1,v2)->v1.name.compareToIgnoreCase(v2.name));
        }
        return map;
    }

    public static void dfs(Vertex vertex, int level) {
        vertex.visited = true;
        sb.append("-");
        for (int i = 0; i < level; i++) {
            sb.append("---");
        }
        sb.append(vertex.name).append("\n");
        for (Vertex e : vertex.neighbor) {
            if (!e.visited) {
                dfs(e, level + 1);
            }
        }

    }

    public static class Vertex {
        String name;
        ArrayList<Vertex> neighbor = new ArrayList<>();
        boolean visited;

        public Vertex(String name) {
            this.name = name;
            this.visited = false;
        }

        public void addNeighbor(Vertex vertex) {
            this.neighbor.add(vertex);
        }

    }

}

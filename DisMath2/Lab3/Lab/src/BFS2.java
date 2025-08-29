import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Queue;

public class BFS2 {
    static InputReader rd;

    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        ArrayList<Vertex> visitedGraph = new ArrayList<>();
        rd = new InputReader(System.in);
        int n = rd.nextInt();
        int m = rd.nextInt();
        Vertex[] graph = readGraph(n, m);
        bfs(graph[0], visitedGraph);
        for (Vertex e : visitedGraph) {
            sb.append(e.id).append(" ");
        }
        System.out.println(sb);
    }

    public static Vertex[] readGraph(int n, int m) {
        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i);
        }
        for (int i = 0; i < m; i++) {
            int u = rd.nextInt();
            int v = rd.nextInt();
            Vertex vVertex = graph[v];
            graph[u].addNeighbor(vVertex);
            Vertex uVertex = graph[u];
            graph[v].addNeighbor(uVertex);
        }
        for (Vertex e : graph) {
            e.neighbor.sort((v1, v2) -> compare(v1, v2));
        }
        return graph;
    }

    public static void bfs(Vertex vertex, ArrayList<Vertex> visitedGraph) {
        Queue<Vertex> q = new ArrayDeque<Vertex>();
        vertex.visit = true;
        q.add(vertex);
        while (!q.isEmpty()) {
            Vertex current = q.poll();
            visitedGraph.add(current);
            for (Vertex e : current.neighbor) {
                if (!e.visit) {
                    q.add(e);
                    e.visit = true;
                }
            }
        }
    }

    public static class Vertex {
        int id;
        boolean visit;
        ArrayList<Vertex> neighbor = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
            visit = false;
        }

        public void addNeighbor(Vertex vertex) {
            this.neighbor.add(vertex);
        }
    }

    public static int compare(Vertex v1, Vertex v2) {
        return Integer.compare(v1.id, v2.id);
    }

    static class InputReader {
        private byte[] inbuf = new byte[2 << 23];
        public int lenbuf = 0, ptrbuf = 0;
        public InputStream is;

        public InputReader(InputStream stream) throws IOException {

            inbuf = new byte[2 << 23];
            lenbuf = 0;
            ptrbuf = 0;
            is = System.in;
            lenbuf = is.read(inbuf);
        }

        public InputReader(FileInputStream stream) throws IOException {
            inbuf = new byte[2 << 23];
            lenbuf = 0;
            ptrbuf = 0;
            is = stream;
            lenbuf = is.read(inbuf);
        }

        public boolean hasNext() throws IOException {
            if (skip() >= 0) {
                ptrbuf--;
                return true;
            }
            return false;
        }

        public String nextLine() throws IOException {
            int b = skip();
            StringBuilder sb = new StringBuilder();
            while (!isSpaceChar(b) && b != ' ') { // when nextLine, ()
                sb.appendCodePoint(b);
                b = readByte();
            }
            return sb.toString();
        }

        public String next() {
            int b = skip();
            StringBuilder sb = new StringBuilder();
            while (!(isSpaceChar(b))) { // when nextLine, (isSpaceChar(b) && b
                                        // != ' ')
                sb.appendCodePoint(b);
                b = readByte();
            }
            return sb.toString();
        }

        private int readByte() {
            if (lenbuf == -1)
                throw new InputMismatchException();
            if (ptrbuf >= lenbuf) {
                ptrbuf = 0;
                try {
                    lenbuf = is.read(inbuf);
                } catch (IOException e) {
                    throw new InputMismatchException();
                }
                if (lenbuf <= 0)
                    return -1;
            }
            return inbuf[ptrbuf++];
        }

        private boolean isSpaceChar(int c) {
            return !(c >= 33 && c <= 126);
        }

        private double nextDouble() {
            return Double.parseDouble(next());
        }

        public Character nextChar() {
            return skip() >= 0 ? (char) skip() : null;
        }

        private int skip() {
            int b;
            while ((b = readByte()) != -1 && isSpaceChar(b))
                ;
            return b;
        }

        public int nextInt() {
            int num = 0, b;
            boolean minus = false;
            while ((b = readByte()) != -1 && !((b >= '0' && b <= '9') || b == '-'))
                ;
            if (b == '-') {
                minus = true;
                b = readByte();
            }

            while (true) {
                if (b >= '0' && b <= '9') {
                    num = num * 10 + (b - '0');
                } else {
                    return minus ? -num : num;
                }
                b = readByte();
            }
        }

        public long nextLong() {
            long num = 0;
            int b;
            boolean minus = false;
            while ((b = readByte()) != -1 && !((b >= '0' && b <= '9') || b == '-'))
                ;
            if (b == '-') {
                minus = true;
                b = readByte();
            }

            while (true) {
                if (b >= '0' && b <= '9') {
                    num = num * 10 + (b - '0');
                } else {
                    return minus ? -num : num;
                }
                b = readByte();
            }
        }
    }
}

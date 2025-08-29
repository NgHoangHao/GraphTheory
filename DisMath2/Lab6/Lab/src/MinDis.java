import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.PriorityQueue;

 class MinDis {
    static InputReader rd;

    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        rd = new InputReader(System.in);
        int n = rd.nextInt();
        int m = rd.nextInt();
        Vertex[] graph = readGraph(n, m);
        dijsktra(graph);
        for (int i = 1; i < graph.length; i++) {
            if (graph[i].distance == Integer.MAX_VALUE / 2) {
                sb.append(-1).append(" ");
            } else {
                sb.append(graph[i].distance).append(" ");

            }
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
            int length = rd.nextInt();
            graph[u].addNeighbor(new Edge(length, graph[v]));
            graph[v].addNeighbor(new Edge(length, graph[u]));
        }
        return graph;

    }

    public static void dijsktra(Vertex[] graph) {
        PriorityQueue<Vertex> queue = new PriorityQueue<>((v1, v2) -> v1.distance - v2.distance);
        queue.add(graph[0]);
        graph[0].distance=0;
        while (!queue.isEmpty()) {
            Vertex minVertex = queue.poll();
            if (minVertex.visit) {
                continue;
            }
            minVertex.visit = true;
            if (minVertex.distance == Integer.MAX_VALUE / 2) {
                break;
            }
            for (Edge e : minVertex.neighbor) {
                Vertex v = e.endpoint;
                int w = e.length;
                if (!v.visit && v.distance > minVertex.distance + w) {
                    v.distance = minVertex.distance + w;
                    Vertex clone = new Vertex(v.id);
                    clone.distance = v.distance;
                    clone.neighbor=v.neighbor;
                    queue.add(clone);
                }
            }
        }

    }

    public static class Vertex {
        int id;
        int distance;
        ArrayList<Edge> neighbor = new ArrayList<>();
        boolean visit;

        public Vertex(int id) {
            this.id = id;
            this.distance = Integer.MAX_VALUE / 2;
        }

        public void addNeighbor(Edge edge) {
            this.neighbor.add(edge);
        }

    }

    public static class Edge {
        int length;
        Vertex endpoint;

        public Edge(int length, Vertex endpoint) {
            this.length = length;
            this.endpoint = endpoint;
        }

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

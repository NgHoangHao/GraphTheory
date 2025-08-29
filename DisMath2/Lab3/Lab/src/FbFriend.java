import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;

 class FbFriend {
    static InputReader rd;
    static HashMap<Integer, String> map = new HashMap<>();
    static int component = 0;

    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        rd = new InputReader(System.in);
        int n = rd.nextInt();
        int m = rd.nextInt();
        Vertex[] graph = readGraph(n, m);
        for (int i = 1; i < graph.length; i++) {
            if (!graph[i].visit) {
                ArrayList<Vertex> visitedGraph = new ArrayList<>();
                dfs(graph[i], visitedGraph);
                int male = 0;
                int female = 0;
                for (Vertex e : visitedGraph) {
                    if (e.gender.equals("Nam")) {
                        male++;
                    } else {
                        female++;
                    }
                }
                map.put(component, male + " " + female);
                component++;
            }
        }
        for (int i = 1; i < graph.length; i++) {
            sb.append(i).append(" ").append(map.get(graph[i].componentID)).append("\n");
        }
        System.out.println(sb);

    }

    public static Vertex[] readGraph(int n, int m) {
        Vertex[] graph = new Vertex[n + 1];
        for (int i = 1; i < graph.length; i++) {
            String gender = rd.next();
            graph[i] = new Vertex(i, gender);
        }
        for (int i = 0; i < m; i++) {
            int u = rd.nextInt();
            int v = rd.nextInt();
            Vertex uVertex = graph[u];
            Vertex vVertex = graph[v];
            uVertex.addNeighbor(vVertex);
            vVertex.addNeighbor(uVertex);
        }
        for (int i = 1; i < graph.length; i++) {
            graph[i].neighbor.sort((v1, v2) -> compare(v1, v2));
        }
        return graph;
    }

    public static void dfs(Vertex vertex, ArrayList<Vertex> visitedGraph) {
        vertex.visit = true;
        vertex.componentID = component;
        visitedGraph.add(vertex);
        for (Vertex e : vertex.neighbor) {
            if (!e.visit) {
                dfs(e, visitedGraph);
            }
        }
    }

    public static class Vertex {
        int id;
        String gender;
        boolean visit = false;
        int componentID;
        ArrayList<Vertex> neighbor = new ArrayList<>();

        public Vertex(int id, String gender) {
            this.id = id;
            this.gender = gender;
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

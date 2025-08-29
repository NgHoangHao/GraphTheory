import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.InputMismatchException;

 class Balance {
    static InputReader rd;
    static Vertex root=null;
    static long totalWeight;
    static long minDiff = Long.MAX_VALUE / 2;

    public static void main(String[] args) throws IOException {
        rd = new InputReader(System.in);
        int n = rd.nextInt();
        Vertex[] graph = readGraph(n);
        dfs(graph[1]);
        if (root == null) {
            System.out.println(-1);
        } else {
            System.out.println(root.id + " " + Math.min(root.w1, root.w2) + " " + Math.max(root.w1, root.w2));

        }
    }

    public static Vertex[] readGraph(int n) {
        Vertex[] graph = new Vertex[n + 1];
        for (int i = 1; i <= n; i++) {
            long weight = rd.nextLong();
            graph[i] = new Vertex(i, weight);
            totalWeight += weight;
        }
        for (int i = 0; i < n - 1; i++) {
            int u = rd.nextInt();
            int v = rd.nextInt();
            graph[u].addNeighbor(graph[v]);
            graph[v].addNeighbor(graph[u]);
        }
        return graph;
    }

    public static void dfs(Vertex vertex) {
        vertex.visit = true;
        for (Vertex e : vertex.neighbor) {
            if (!e.visit) {
                dfs(e);
                vertex.totalWeight += e.totalWeight;
                if (vertex.neighbor.size() == 2) {
                    vertex.w1 = e.totalWeight;
                    vertex.w2 = totalWeight - vertex.weight - vertex.w1;
                    long min = Math.abs(vertex.w1 - vertex.w2);
                    if (minDiff > min || minDiff == min && vertex.id < root.id) {
                        root = vertex;
                        minDiff = min;
                    }
                }
            }
        }
    }

    public static class Vertex {
        int id;
        ArrayList<Vertex> neighbor = new ArrayList<>();
        long w1;
        long w2;
        long weight;
        long totalWeight;
        boolean visit;

        public Vertex(int id, long weight) {
            this.id = id;
            this.weight = weight;
            this.totalWeight = weight;
        }

        public void addNeighbor(Vertex vertex) {
            this.neighbor.add(vertex);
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

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class MinimumSpanningTree {
    static InputReader rd;

    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        rd = new InputReader(System.in);
        int n = rd.nextInt();
        int m = rd.nextInt();
        ArrayList<Edge> edges = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int endpoint1 = rd.nextInt();
            int endpoint2 = rd.nextInt();
            int weight = rd.nextInt();
            Edge edge = new Edge(endpoint1, endpoint2, weight);
            edges.add(edge);
        }
        edges.sort((e1, e2) -> compare(e1, e2));
        DisjointSet set = new DisjointSet(n);
        List<Edge> selectedEdges = new ArrayList<>();
        int count = 0;
        int totalWeight = 0;
        boolean flag = true;
        for (Edge e : edges) {
            if (!set.isSameConnectedComponent(e.endpoint1, e.endpoint2)) {
                set.union(e.endpoint1, e.endpoint2);
                selectedEdges.add(e);
                totalWeight += e.weight;
                count++;
                if (count == n - 1) {
                    break;
                }
            }
        }
        if (count < n - 1) {
            sb.append("-1");
        } else {
            sb.append(totalWeight);
        }
        System.out.println(sb);

    }

    public static class Edge {
        int endpoint1;
        int endpoint2;
        int weight;

        public Edge(int endpoint1, int endpoint2, int weight) {
            this.endpoint1 = endpoint1;
            this.endpoint2 = endpoint2;
            this.weight = weight;
        }

    }

    public static class DisjointSet {
        int[] parent;

        public DisjointSet(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public boolean isSameConnectedComponent(int u, int v) {
            int uRoot = find(u);
            int vRoot = find(v);
            return uRoot == vRoot;
        }

        public int find(int vertex) {
            if (vertex != parent[vertex]) {
                parent[vertex] = find(parent[vertex]);
            }
            return parent[vertex];
        }

        public void union(int u, int v) {
            if (!isSameConnectedComponent(u, v)) {
                int uRoot = find(u);
                int vRoot = find(v);
                parent[uRoot] = vRoot;
            }
        }
    }

    public static int compare(Edge e1, Edge e2) {
        return Integer.compare(e1.weight, e2.weight);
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

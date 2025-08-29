import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.InputMismatchException;

 public class Birthday {
    static InputReader rd;

    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        rd = new InputReader(System.in);
        int n = rd.nextInt();
        int m = rd.nextInt();
        int d = rd.nextInt();
        int k = rd.nextInt();
        Vertex[] graph = readGraph(n, m);
        for (int i = 0; i < graph.length; i++) {
            for (Vertex e : graph[i].neighbor) {
                if(d+k<=365){
                    if(e.birthday>=d&&e.birthday<=d+k){
                        graph[i].countBirthFriend++;
                    }
                }else{
                    if(e.birthday>=d||e.birthday<=d+k-365){
                        graph[i].countBirthFriend++;
                    }
                }
            }
        }
        for (int i = 0; i < graph.length; i++) {
            sb.append(graph[i].countBirthFriend).append(" ");
        }
        System.out.println(sb);
    }

    public static Vertex[] readGraph(int n, int m) {
        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < n; i++) {
            int birthday = rd.nextInt();
            graph[i] = new Vertex(i, birthday);
        }
        for (int i = 0; i < m; i++) {
            int u = rd.nextInt();
            int v = rd.nextInt();
            graph[u].addNeighbor(graph[v]);
            graph[v].addNeighbor(graph[u]);
        }
        return graph;
    }

    public static class Vertex {
        int id;
        boolean visit;
        int birthday;
        int countBirthFriend = 0;
        ArrayList<Vertex> neighbor = new ArrayList<>();

        public Vertex(int id, int birthday) {
            this.id = id;
            this.birthday = birthday;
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

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpClient.Version;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

class DFS {
    static InputReader rd;
    static HashMap<Integer, PriorityQueue<Integer>> map = new HashMap<>();
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        rd = new InputReader(System.in);
        int n=rd.nextInt();
        HashMap<String,Vertex>graph= readGraph(n);
        String root=rd.next();
        String keyWord=rd.next();
        dfs(graph.get(root), keyWord);
        System.out.println(sb);
    }

    public static HashMap<String, Vertex> readGraph(int n) {
        HashMap<String, Vertex> graph = new HashMap<>();
        for (int i = 0; i < n - 1; i++) {
            String uName = rd.next();
            if (graph.get(uName) == null) {
                Vertex vertex = new Vertex(uName);
                graph.put(uName, vertex);
            }
            String vName = rd.next();
            if (graph.get(vName) == null) {
                Vertex vertex = new Vertex(vName);
                graph.put(vName, vertex);
            }
            graph.get(vName).addNeighbor(graph.get(uName));
            graph.get(uName).addNeighbor(graph.get(vName));
        }
        for (Vertex e : graph.values()) {
            e.neighbor.sort((v1, v2) -> v1.name.compareToIgnoreCase(v2.name));
        }
        return graph;
    }

    public static void dfs(Vertex vertex,String keyWord){
        vertex.visit=true;
        for(Vertex e:vertex.neighbor){
            if(!e.visit){
                if(e.neighbor.size()==1&&e.name.toLowerCase().contains(keyWord.toLowerCase())){
                    vertex.contain++;
                }
                dfs(e, keyWord);
                vertex.contain+=e.contain;
            }
        }
        if(vertex.contain>0){
            sb.append(vertex.name).append(vertex.contain).append("\n");
        }
    }

    public static class Vertex {
        String name;
        ArrayList<Vertex> neighbor = new ArrayList<>();
        boolean visit;
        int contain;

        public Vertex(String name) {
            this.name = name;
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

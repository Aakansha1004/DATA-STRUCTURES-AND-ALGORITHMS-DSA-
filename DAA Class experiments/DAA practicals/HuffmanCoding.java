import java.util.PriorityQueue;
 
public class HuffmanCoding {
 
    static class Node implements Comparable<Node> {
        char data; int freq;
        Node left, right;
        Node(char d, int f) { data=d; freq=f; }
        public int compareTo(Node o) { return this.freq - o.freq; }
    }
 
    static void printCodes(Node root, String code) {
        if (root == null) return;
        if (root.data != '$') System.out.println(root.data + " : " + code);
        printCodes(root.left,  code + "0");
        printCodes(root.right, code + "1");
    }
 
    static void huffman(char[] chars, int[] freq) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (int i = 0; i < chars.length; i++) pq.add(new Node(chars[i], freq[i]));
        while (pq.size() > 1) {
            Node l = pq.poll(), r = pq.poll();
            Node top = new Node('$', l.freq + r.freq);
            top.left = l; top.right = r;
            pq.add(top);
        }
        printCodes(pq.poll(), "");
    }
 
    public static void main(String[] args) {
        char[] chars = {'a','b','c','d','e','f'};
        int[]  freq  = {5, 9, 12, 13, 16, 45};
        huffman(chars, freq);
    }
}

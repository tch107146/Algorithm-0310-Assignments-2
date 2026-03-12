import java.util.PriorityQueue;
import java.util.Comparator;

class HuffmanNode {
    int freq;
    char c;
    HuffmanNode left;
    HuffmanNode right;
}

class ImplementComparator implements Comparator<HuffmanNode> {
    public int compare(HuffmanNode x, HuffmanNode y) {
        return x.freq - y.freq;
    }
}

public class Algorithm_0310_Assignments_2 {

    // 規則：向左 0，向右 1
    public static void printCode(HuffmanNode root, String s) {
        if (root.left == null && root.right == null && Character.isLetter(root.c)) {
            System.out.println(root.c + " : " + s);
            return;
        }
        
        if (root.left != null) {
            printCode(root.left, s + "0");
        }

        if (root.right != null) {
            printCode(root.right, s + "1");
        }
    }

    public static void main(String[] args) {
        char[] charArray = { 'A', 'B', 'C', 'D', 'E', 'F' };
        int[] charFreq = { 5, 9, 12, 13, 16, 45 };
        int n = charArray.length;

        PriorityQueue<HuffmanNode> q = new PriorityQueue<HuffmanNode>(n, new ImplementComparator());

        for (int i = 0; i < n; i++) {
            HuffmanNode hn = new HuffmanNode();
            hn.c = charArray[i];
            hn.freq = charFreq[i];
            hn.left = null;
            hn.right = null;
            q.add(hn);
        }

        HuffmanNode root = null;

        while (q.size() > 1) {
            HuffmanNode x = q.peek();
            q.poll();
            
            HuffmanNode y = q.peek();
            q.poll();

            HuffmanNode f = new HuffmanNode();
            f.freq = x.freq + y.freq;
            f.c = '-'; 
            f.left = x;
            f.right = y;
            root = f;

            q.add(f);
        }

        System.out.println("--- Assignment 2: Huffman Coding ---");
        System.out.println("Generated Huffman Codes:");
        printCode(root, "");
        
        System.out.println("\nTime Complexity Analysis:");
        System.out.println("- Extracting min/second min and inserting back takes O(log n) per operation.");
        System.out.println("- Total Time Complexity: O(n log n)");
    }
}
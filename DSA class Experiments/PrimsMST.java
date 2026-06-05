public class PrimsMST {
 
    static final int V = 5;
 
    static int minKey(int[] key, boolean[] inMST) {
        int min = Integer.MAX_VALUE, idx = -1;
        for(int v=0;v<V;v++)
            if(!inMST[v] && key[v] < min){ min=key[v]; idx=v; }
        return idx;
    }
 
    static void primMST(int[][] graph) {
        int[] parent = new int[V];
        int[] key    = new int[V];
        boolean[] inMST = new boolean[V];
        java.util.Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0; parent[0] = -1;
        for(int i=0;i<V-1;i++){
            int u = minKey(key, inMST);
            inMST[u] = true;
            for(int v=0;v<V;v++)
                if(graph[u][v]!=0 && !inMST[v] && graph[u][v] < key[v])
                    { parent[v]=u; key[v]=graph[u][v]; }
        }
        System.out.println("Edge\tWeight");
        int total=0;
        for(int i=1;i<V;i++){
            System.out.println(parent[i]+" - "+i+"\t"+graph[i][parent[i]]);
            total+=graph[i][parent[i]];
        }
        System.out.println("Total: "+total);
    }
 
    public static void main(String[] args){
        int[][] g={{0,2,0,6,0},{2,0,3,8,5},{0,3,0,0,7},{6,8,0,0,9},{0,5,7,9,0}};
        primMST(g);
    }
}

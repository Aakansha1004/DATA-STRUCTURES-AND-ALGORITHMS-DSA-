public class BellmanFord {
 
    static void bellmanFord(int[][] edges, int V, int E, int src) {
        int[] dist = new int[V];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        for (int i = 1; i <= V-1; i++)
            for (int[] e : edges)
                if (dist[e[0]] != Integer.MAX_VALUE && dist[e[0]]+e[2] < dist[e[1]])
                    dist[e[1]] = dist[e[0]]+e[2];
        for (int[] e : edges)
            if (dist[e[0]] != Integer.MAX_VALUE && dist[e[0]]+e[2] < dist[e[1]]) {
                System.out.println("Graph contains negative weight cycle!");
                return;
            }
        System.out.println("Vertex\tDistance from Source");
        for (int i=0;i<V;i++) System.out.println(i+"\t"+dist[i]);
    }
 
    public static void main(String[] args) {
        int[][] edges = {{0,1,-1},{0,2,4},{1,2,3},{1,3,2},{1,4,2},
                         {3,2,5},{3,1,1},{4,3,-3}};
        bellmanFord(edges, 5, edges.length, 0);
    }
}

import java.util.*;
 
public class Dijkstra {
 
    static void dijkstra(List<List<int[]>> adj, int src, int V) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        dist[src] = 0;
        pq.offer(new int[]{0, src});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d=cur[0], u=cur[1];
            if (d > dist[u]) continue;
            for (int[] nb : adj.get(u)) {
                int w=nb[0], v=nb[1];
                if (dist[u]+w < dist[v]) {
                    dist[v]=dist[u]+w;
                    pq.offer(new int[]{dist[v],v});
                }
            }
        }
        System.out.println("Vertex\tDist from src");
        for(int i=0;i<V;i++) System.out.println(i+"\t"+dist[i]);
    }
 
    public static void main(String[] args) {
        int V=9;
        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<V;i++) adj.add(new ArrayList<>());
        int[][] e={{0,1,4},{0,7,8},{1,2,8},{1,7,11},{2,3,7},{2,5,4},
                   {2,8,2},{3,4,9},{3,5,14},{4,5,10},{5,6,2},{6,7,1},
                   {6,8,6},{7,8,7}};
        for(int[] x:e){
            adj.get(x[0]).add(new int[]{x[2],x[1]});
            adj.get(x[1]).add(new int[]{x[2],x[0]});
        }
        dijkstra(adj,0,V);
    }
}

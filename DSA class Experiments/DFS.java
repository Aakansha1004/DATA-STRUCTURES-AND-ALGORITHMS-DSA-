import java.util.*;
 
public class DFS {
 
    static void dfsUtil(List<List<Integer>> adj, int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");
        for (int v : adj.get(u))
            if (!visited[v]) dfsUtil(adj, v, visited);
    }
 
    static void dfs(List<List<Integer>> adj, int start, int V) {
        boolean[] visited = new boolean[V];
        System.out.print("DFS: ");
        dfsUtil(adj, start, visited);
    }
 
    public static void main(String[] args) {
        int V = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++) adj.add(new ArrayList<>());
        adj.get(0).addAll(Arrays.asList(1,2));
        adj.get(1).addAll(Arrays.asList(0,3,4));
        adj.get(2).addAll(Arrays.asList(0,5));
        adj.get(3).add(1); adj.get(4).add(1); adj.get(5).add(2);
        dfs(adj, 0, V);
    }
}


import java.util.*;
 
public class NetworkDelayTime {
 
    static int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++) adj.add(new ArrayList<>());
        for(int[] t:times) adj.get(t[0]).add(new int[]{t[2],t[1]});
        int[] dist=new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<int[]> pq=new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        dist[k]=0; pq.offer(new int[]{0,k});
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            int d=cur[0],u=cur[1];
            if(d>dist[u]) continue;
            for(int[] nb:adj.get(u))
                if(dist[u]+nb[0]<dist[nb[1]]){
                    dist[nb[1]]=dist[u]+nb[0];
                    pq.offer(new int[]{dist[nb[1]],nb[1]});
                }
        }
        int ans=0;
        for(int i=1;i<=n;i++) ans=Math.max(ans,dist[i]);
        return ans==Integer.MAX_VALUE?-1:ans;
    }
 
    public static void main(String[] args){
        int[][] times={{2,1,1},{2,3,1},{3,4,1}};
        System.out.println(networkDelayTime(times,4,2));
    }
}
 

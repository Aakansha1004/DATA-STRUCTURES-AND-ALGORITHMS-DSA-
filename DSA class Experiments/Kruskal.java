import java.util.*;
 
public class Kruskal {
 
    static int[] parent, rank;
 
    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
 
    static boolean union(int x, int y) {
        int px=find(x), py=find(y);
        if(px==py) return false;
        if(rank[px]<rank[py]){int t=px;px=py;py=t;}
        parent[py]=px;
        if(rank[px]==rank[py]) rank[px]++;
        return true;
    }
 
    public static void main(String[] args) {
        int V=4;
        int[][] edges={{0,1,10},{0,2,6},{0,3,5},{1,3,15},{2,3,4}};
        Arrays.sort(edges,(a,b)->a[2]-b[2]);
        parent=new int[V]; rank=new int[V];
        for(int i=0;i<V;i++) parent[i]=i;
        System.out.println("Edge\t\tWeight");
        int total=0;
        for(int[] e:edges){
            if(union(e[0],e[1])){
                System.out.println(e[0]+" - "+e[1]+"\t\t"+e[2]);
                total+=e[2];
            }
        }
        System.out.println("Total MST weight: "+total);
    }
}

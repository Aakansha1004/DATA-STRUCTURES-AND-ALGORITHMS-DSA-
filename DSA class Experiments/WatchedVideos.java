import java.util.*;

class WatchedVideos {

    static List<String> watchedVideosByFriends(List<List<String>> watchedVideos,
            int[][] friends, int id, int level) {

        int n = friends.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.add(id);
        visited[id] = true;
        int curLevel = 0;

        while (!q.isEmpty() && curLevel < level) {
            int sz = q.size();
            while (sz-- > 0) {
                int u = q.poll();
                for (int v : friends[u])
                    if (!visited[v]) { visited[v] = true; q.add(v); }
            }
            curLevel++;
        }

        Map<String, Integer> freq = new TreeMap<>();
        while (!q.isEmpty())
            for (String v : watchedVideos.get(q.poll()))
                freq.merge(v, 1, Integer::sum);

        List<String> res = new ArrayList<>(freq.keySet());
        res.sort((a, b) -> freq.get(a) != freq.get(b) ? freq.get(a) - freq.get(b) : a.compareTo(b));
        return res;
    }

    public static void main(String[] args) {
        List<List<String>> w = Arrays.asList(
            Arrays.asList("A", "B"), Arrays.asList("C"),
            Arrays.asList("B", "C"), Arrays.asList("D"));

        int[][] fr = {{1, 2}, {0, 3}, {0, 3}, {1, 2}};

        System.out.println(watchedVideosByFriends(w, fr, 0, 1));
    }
}
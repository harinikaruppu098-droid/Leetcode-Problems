
class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        int[] in = new int[n];
        boolean[][] graph = new boolean[n][n];

        for(int[] p : prerequisites) {
            graph[p[1]][p[0]] = true;
            in[p[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            if(in[i] == 0) q.add(i);
        }

        int count = 0;
        while(!q.isEmpty()) {
            int u = q.poll();
            count++;

            for(int v = 0; v < n; v++) {
                if(graph[u][v]) {
                    in[v]--;
                    if(in[v] == 0) q.add(v);
                }
            }
        }
        return count == n;
    }
}

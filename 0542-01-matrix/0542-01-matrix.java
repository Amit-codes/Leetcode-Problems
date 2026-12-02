class Solution {
    static class Pair {
        int i;
        int j;

        public Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;

        int[] dx = new int[] { -1, 1, 0, 0 };
        int[] dy = new int[] { 0, 0, -1, 1 };

        int[][] dist = new int[n][m];
        for(int row[]:dist){
            Arrays.fill(row,-1);
        }

        Queue<Pair> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 0 ){
                    q.add(new Pair(i, j));
                    dist[i][j] = 0;
                   
                }
            }
        }

        while (!q.isEmpty()) {
            Pair front = q.poll();
            for (int k = 0; k < 4; k++) {
                int ni = front.i + dx[k];
                int nj = front.j + dy[k];
                if (ni >= 0 && ni < n && nj >= 0 && nj < m && dist[ni][nj] == -1) {
                    q.add(new Pair(ni, nj));
                    dist[ni][nj] = dist[front.i][front.j] + 1;
                }
            }
        }
        return dist;
    }
}
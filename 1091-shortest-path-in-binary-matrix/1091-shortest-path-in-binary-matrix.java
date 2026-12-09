class Solution {
    static class Pair {
        int i;
        int j;

        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0)
            return -1;

        // up down left right upper-left upper-right bottom-left bottom-right
        int[] dx = { -1, -1, 1, 1, -1, 1, 0, 0, };
        int[] dy = { -1, 1, -1, 1, 0, 0, -1, 1, };

        Queue<Pair> q = new ArrayDeque<>();

        q.add(new Pair(0, 0));
        grid[0][0] = 1;

        // bfs
        while (!q.isEmpty()) {
            Pair front = q.poll();

            for (int k = 0; k < 8; k++) {
                int ni = front.i + dx[k];
                int nj = front.j + dy[k];
                if (ni < n && ni >= 0 && nj >= 0 && nj < n && grid[ni][nj] == 0) {
                    grid[ni][nj] = grid[front.i][front.j] + 1;
                    q.add(new Pair(ni, nj));
                }
            }
        }
        if(grid[n-1][n-1]==0) return -1;
        return grid[n - 1][n - 1];
    }
}
class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        int[] mask = {1, 2, 4, 8};

        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        Queue<Integer> q = new ArrayDeque<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                int val = grid[r][c];

                boolean entrance =
                    (r == 0 && (val & 1) != 0) ||
                    (c == n - 1 && (val & 2) != 0) ||
                    (r == m - 1 && (val & 4) != 0) ||
                    (c == 0 && (val & 8) != 0);

                if (entrance) {
                    dist[r][c] = 1;
                    q.offer(r * n + c);
                }
            }
        }

        while (!q.isEmpty()) {

            int curr = q.poll();

            int r = curr / n;
            int c = curr % n;

            if (r == target[0] && c == target[1]) {
                return dist[r][c];
            }

            for (int d = 0; d < 4; d++) {

                if ((grid[r][c] & mask[d]) == 0) {
                    continue;
                }

                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                if (dist[nr][nc] != -1) {
                    continue;
                }

                dist[nr][nc] = dist[r][c] + 1;
                q.offer(nr * n + nc);
            }
        }
        return -1;
    }
}
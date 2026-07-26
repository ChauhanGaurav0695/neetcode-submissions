
class Solution {

    static int[] rm = {-1, 1, 0, 0};
    static int[] cm = {0, 0, -1, 1};

    public void islandsAndTreasure(int[][] grid) {

        Queue<int[]> queue = new LinkedList<>();

        // Step 1: Add all treasures (gates) to the queue
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                }
            }
        }

        // Step 2: BFS
        while (!queue.isEmpty()) {

            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {

                int nr = r + rm[i];
                int nc = c + cm[i];

                // Out of bounds
                if (nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length) {
                    continue;
                }

                // Skip walls and already processed cells
                // Empty rooms are Integer.MAX_VALUE
                if (grid[nr][nc] != Integer.MAX_VALUE) {
                    continue;
                }

                // Distance = parent's distance + 1
                grid[nr][nc] = grid[r][c] + 1;

                queue.offer(new int[]{nr, nc});
            }
        }
    }
}
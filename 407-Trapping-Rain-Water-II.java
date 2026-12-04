import java.util.*;

class Solution {
    private static class Cell implements Comparable<Cell> {
        int row;
        int col;
        int height;

        Cell(int row, int col, int height) {
            this.row = row;
            this.col = col;
            this.height = height;
        }

        @Override
        public int compareTo(Cell other) {
            return Integer.compare(this.height, other.height);
        }
    }

    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        if (m < 3 || n < 3) {
            return 0;
        }

        boolean[][] visited = new boolean[m][n];
        PriorityQueue<Cell> minHeap = new PriorityQueue<>();

        // Add top and bottom border cells
        for (int c = 0; c < n; c++) {
            minHeap.offer(new Cell(0, c, heightMap[0][c]));
            visited[0][c] = true;

            minHeap.offer(new Cell(m - 1, c, heightMap[m - 1][c]));
            visited[m - 1][c] = true;
        }

        // Add left and right border cells (excluding corners already added)
        for (int r = 1; r < m - 1; r++) {
            minHeap.offer(new Cell(r, 0, heightMap[r][0]));
            visited[r][0] = true;

            minHeap.offer(new Cell(r, n - 1, heightMap[r][n - 1]));
            visited[r][n - 1] = true;
        }

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int trappedWater = 0;

        while (!minHeap.isEmpty()) {
            Cell curr = minHeap.poll();

            for (int[] d : dirs) {
                int nr = curr.row + d[0];
                int nc = curr.col + d[1];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    int neighborHeight = heightMap[nr][nc];

                    if (neighborHeight < curr.height) {
                        trappedWater += curr.height - neighborHeight;
                    }

                    minHeap.offer(new Cell(nr, nc, Math.max(neighborHeight, curr.height)));
                }
            }
        }

        return trappedWater;
    }
}
package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.TreeSet;

public class Day09 {

    private List<long[]> tiles;

    public Day09() {
        readInput();
    }

    public void part1() {
        long best = 0;

        for (int i = 0; i < this.tiles.size(); i++) {
            for (int j = i + 1; j < this.tiles.size(); j++) {
                best = Math.max(best, area(this.tiles.get(i), this.tiles.get(j)));
            }
        }

        System.out.println(best);
    }

    public void part2() {
        long[] xs = compress(0);
        long[] ys = compress(1);
        int width = xs.length * 2 + 1;
        int height = ys.length * 2 + 1;
        boolean[][] border = new boolean[width][height];

        for (int i = 0; i < this.tiles.size(); i++) {
            long[] from = this.tiles.get(i);
            long[] to = this.tiles.get((i + 1) % this.tiles.size());
            int x1 = index(xs, from[0]);
            int x2 = index(xs, to[0]);
            int y1 = index(ys, from[1]);
            int y2 = index(ys, to[1]);

            for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++) {
                for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); y++) {
                    border[x][y] = true;
                }
            }
        }

        boolean[][] outside = floodOutside(border, width, height);
        int[][] outsideSums = new int[width + 1][height + 1];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                outsideSums[x + 1][y + 1] = outsideSums[x][y + 1] + outsideSums[x + 1][y] - outsideSums[x][y] + (outside[x][y] ? 1 : 0);
            }
        }

        long best = 0;

        for (int i = 0; i < this.tiles.size(); i++) {
            for (int j = i + 1; j < this.tiles.size(); j++) {
                long[] first = this.tiles.get(i);
                long[] second = this.tiles.get(j);
                long area = area(first, second);

                if (area <= best) {
                    continue;
                }

                int x1 = Math.min(index(xs, first[0]), index(xs, second[0]));
                int x2 = Math.max(index(xs, first[0]), index(xs, second[0]));
                int y1 = Math.min(index(ys, first[1]), index(ys, second[1]));
                int y2 = Math.max(index(ys, first[1]), index(ys, second[1]));

                int outsideCount = outsideSums[x2 + 1][y2 + 1] - outsideSums[x1][y2 + 1] - outsideSums[x2 + 1][y1] + outsideSums[x1][y1];

                if (outsideCount == 0) {
                    best = area;
                }
            }
        }

        System.out.println(best);
    }

    private boolean[][] floodOutside(boolean[][] border, int width, int height) {
        boolean[][] outside = new boolean[width][height];
        Deque<int[]> stack = new ArrayDeque<>();

        outside[0][0] = true;
        stack.push(new int[]{0, 0});

        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!stack.isEmpty()) {
            int[] cell = stack.pop();

            for (int[] step : steps) {
                int x = cell[0] + step[0];
                int y = cell[1] + step[1];

                if (x < 0 || y < 0 || x >= width || y >= height || outside[x][y] || border[x][y]) {
                    continue;
                }

                outside[x][y] = true;
                stack.push(new int[]{x, y});
            }
        }

        return outside;
    }

    private long[] compress(int axis) {
        TreeSet<Long> values = new TreeSet<>();

        for (long[] tile : this.tiles) {
            values.add(tile[axis]);
        }

        return values.stream().mapToLong(Long::longValue).toArray();
    }

    private int index(long[] values, long value) {
        return Arrays.binarySearch(values, value) * 2 + 1;
    }

    private long area(long[] first, long[] second) {
        return (Math.abs(first[0] - second[0]) + 1) * (Math.abs(first[1] - second[1]) + 1);
    }

    private void readInput() {
        File file = new File("src/inputs/day09.txt");

        try {
            this.tiles = new ArrayList<>();

            for (String line : Files.readAllLines(file.toPath())) {
                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(",");
                this.tiles.add(new long[]{Long.parseLong(parts[0].trim()), Long.parseLong(parts[1].trim())});
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

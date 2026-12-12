package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day12 {

    private List<List<int[]>> shapes;
    private List<int[]> regions;

    public Day12() {
        readInput();
    }

    public void part1() {
        int fitting = 0;

        for (int[] region : this.regions) {
            if (fits(region)) {
                fitting++;
            }
        }

        System.out.println(fitting);
    }

    private boolean fits(int[] region) {
        int width = region[0];
        int height = region[1];
        int presents = 0;
        int cells = 0;

        for (int shape = 0; shape < this.shapes.size(); shape++) {
            presents += region[shape + 2];
            cells += region[shape + 2] * this.shapes.get(shape).size();
        }

        if (cells > width * height) {
            return false;
        }

        if ((width / 3) * (height / 3) >= presents) {
            return true;
        }

        List<List<List<int[]>>> orientations = new ArrayList<>();
        List<Integer> pieces = new ArrayList<>();

        for (int shape = 0; shape < this.shapes.size(); shape++) {
            orientations.add(orientationsOf(this.shapes.get(shape)));

            for (int i = 0; i < region[shape + 2]; i++) {
                pieces.add(shape);
            }
        }

        return place(new boolean[height][width], pieces, 0, orientations, 0);
    }

    private boolean place(boolean[][] grid, List<Integer> pieces, int index, List<List<List<int[]>>> orientations, int start) {
        if (index == pieces.size()) {
            return true;
        }

        int height = grid.length;
        int width = grid[0].length;
        int shape = pieces.get(index);
        int from = index > 0 && pieces.get(index - 1) == shape ? start : 0;

        for (int position = from; position < width * height; position++) {
            int row = position / width;
            int column = position % width;

            for (List<int[]> orientation : orientations.get(shape)) {
                if (!canPlace(grid, orientation, row, column)) {
                    continue;
                }

                set(grid, orientation, row, column, true);

                if (place(grid, pieces, index + 1, orientations, position)) {
                    return true;
                }

                set(grid, orientation, row, column, false);
            }
        }

        return false;
    }

    private boolean canPlace(boolean[][] grid, List<int[]> cells, int row, int column) {
        for (int[] cell : cells) {
            int r = row + cell[0];
            int c = column + cell[1];

            if (r >= grid.length || c >= grid[0].length || grid[r][c]) {
                return false;
            }
        }

        return true;
    }

    private void set(boolean[][] grid, List<int[]> cells, int row, int column, boolean value) {
        for (int[] cell : cells) {
            grid[row + cell[0]][column + cell[1]] = value;
        }
    }

    private List<List<int[]>> orientationsOf(List<int[]> shape) {
        List<List<int[]>> result = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        List<int[]> current = shape;

        for (int flip = 0; flip < 2; flip++) {
            for (int rotation = 0; rotation < 4; rotation++) {
                List<int[]> normalized = normalize(current);
                String key = keyOf(normalized);

                if (seen.add(key)) {
                    result.add(normalized);
                }

                List<int[]> rotated = new ArrayList<>();

                for (int[] cell : current) {
                    rotated.add(new int[]{cell[1], -cell[0]});
                }

                current = rotated;
            }

            List<int[]> flipped = new ArrayList<>();

            for (int[] cell : current) {
                flipped.add(new int[]{cell[0], -cell[1]});
            }

            current = flipped;
        }

        return result;
    }

    private List<int[]> normalize(List<int[]> cells) {
        int minRow = Integer.MAX_VALUE;
        int minColumn = Integer.MAX_VALUE;

        for (int[] cell : cells) {
            minRow = Math.min(minRow, cell[0]);
            minColumn = Math.min(minColumn, cell[1]);
        }

        List<int[]> result = new ArrayList<>();

        for (int[] cell : cells) {
            result.add(new int[]{cell[0] - minRow, cell[1] - minColumn});
        }

        result.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        return result;
    }

    private String keyOf(List<int[]> cells) {
        StringBuilder key = new StringBuilder();

        for (int[] cell : cells) {
            key.append(cell[0]).append(',').append(cell[1]).append(';');
        }

        return key.toString();
    }

    private void readInput() {
        File file = new File("src/inputs/day12.txt");

        try {
            this.shapes = new ArrayList<>();
            this.regions = new ArrayList<>();
            List<String> lines = Files.readAllLines(file.toPath());
            List<int[]> currentShape = null;
            int shapeRow = 0;

            for (String line : lines) {
                if (line.isBlank()) {
                    currentShape = null;
                    continue;
                }

                if (line.contains("x") && line.contains(":")) {
                    String[] parts = line.split(":");
                    String[] size = parts[0].trim().split("x");
                    String[] counts = parts[1].trim().split("\\s+");
                    int[] region = new int[counts.length + 2];

                    region[0] = Integer.parseInt(size[0]);
                    region[1] = Integer.parseInt(size[1]);

                    for (int i = 0; i < counts.length; i++) {
                        region[i + 2] = Integer.parseInt(counts[i]);
                    }

                    this.regions.add(region);
                } else if (line.endsWith(":")) {
                    currentShape = new ArrayList<>();
                    shapeRow = 0;
                    this.shapes.add(currentShape);
                } else if (currentShape != null) {
                    for (int column = 0; column < line.length(); column++) {
                        if (line.charAt(column) == '#') {
                            currentShape.add(new int[]{shapeRow, column});
                        }
                    }

                    shapeRow++;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

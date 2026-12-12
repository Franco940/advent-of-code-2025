package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Day07 {

    private List<String> manifold;
    private long splits;
    private long timelines;

    public Day07() {
        readInput();
        simulate();
    }

    public void part1() {
        System.out.println(this.splits);
    }

    public void part2() {
        System.out.println(this.timelines);
    }

    private void simulate() {
        int width = this.manifold.getFirst().length();
        long[] beams = new long[width];

        beams[this.manifold.getFirst().indexOf('S')] = 1;

        for (int row = 1; row < this.manifold.size(); row++) {
            String line = this.manifold.get(row);
            long[] next = new long[width];

            for (int column = 0; column < width; column++) {
                if (beams[column] == 0) {
                    continue;
                }

                if (line.charAt(column) == '^') {
                    this.splits++;

                    if (column > 0) {
                        next[column - 1] += beams[column];
                    }

                    if (column < width - 1) {
                        next[column + 1] += beams[column];
                    }
                } else {
                    next[column] += beams[column];
                }
            }

            beams = next;
        }

        for (long count : beams) {
            this.timelines += count;
        }
    }

    private void readInput() {
        File file = new File("src/inputs/day07.txt");

        try {
            this.manifold = Files.readAllLines(file.toPath()).stream()
                    .filter(line -> !line.isBlank())
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

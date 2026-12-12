package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day08 {

    private static final int CONNECTIONS = 1000;

    private List<long[]> boxes;
    private List<int[]> pairs;
    private int connections;

    public Day08() {
        this(CONNECTIONS);
    }

    public Day08(int connections) {
        this.connections = connections;
        readInput();
        buildPairs();
    }

    public void part1() {
        int[] parents = newParents();

        for (int i = 0; i < this.connections && i < this.pairs.size(); i++) {
            union(parents, this.pairs.get(i)[0], this.pairs.get(i)[1]);
        }

        int[] sizes = new int[this.boxes.size()];

        for (int box = 0; box < this.boxes.size(); box++) {
            sizes[find(parents, box)]++;
        }

        Arrays.sort(sizes);

        long product = (long) sizes[sizes.length - 1] * sizes[sizes.length - 2] * sizes[sizes.length - 3];

        System.out.println(product);
    }

    public void part2() {
        int[] parents = newParents();
        int circuits = this.boxes.size();

        for (int[] pair : this.pairs) {
            if (union(parents, pair[0], pair[1])) {
                circuits--;

                if (circuits == 1) {
                    System.out.println(this.boxes.get(pair[0])[0] * this.boxes.get(pair[1])[0]);
                    return;
                }
            }
        }
    }

    private void buildPairs() {
        this.pairs = new ArrayList<>();

        for (int i = 0; i < this.boxes.size(); i++) {
            for (int j = i + 1; j < this.boxes.size(); j++) {
                this.pairs.add(new int[]{i, j});
            }
        }

        this.pairs.sort((a, b) -> Long.compare(distance(a), distance(b)));
    }

    private long distance(int[] pair) {
        long[] first = this.boxes.get(pair[0]);
        long[] second = this.boxes.get(pair[1]);
        long total = 0;

        for (int axis = 0; axis < 3; axis++) {
            long difference = first[axis] - second[axis];
            total += difference * difference;
        }

        return total;
    }

    private int[] newParents() {
        int[] parents = new int[this.boxes.size()];

        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }

        return parents;
    }

    private int find(int[] parents, int box) {
        while (parents[box] != box) {
            parents[box] = parents[parents[box]];
            box = parents[box];
        }

        return box;
    }

    private boolean union(int[] parents, int first, int second) {
        int rootFirst = find(parents, first);
        int rootSecond = find(parents, second);

        if (rootFirst == rootSecond) {
            return false;
        }

        parents[rootFirst] = rootSecond;

        return true;
    }

    private void readInput() {
        File file = new File("src/inputs/day08.txt");

        try {
            this.boxes = new ArrayList<>();

            for (String line : Files.readAllLines(file.toPath())) {
                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(",");
                this.boxes.add(new long[]{Long.parseLong(parts[0]), Long.parseLong(parts[1]), Long.parseLong(parts[2])});
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

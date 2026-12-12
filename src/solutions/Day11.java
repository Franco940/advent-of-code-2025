package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day11 {

    private Map<String, List<String>> outputs;

    public Day11() {
        readInput();
    }

    public void part1() {
        System.out.println(countPaths("you", "out", new HashMap<>()));
    }

    public void part2() {
        long dacFirst = countPaths("svr", "dac", new HashMap<>())
                * countPaths("dac", "fft", new HashMap<>())
                * countPaths("fft", "out", new HashMap<>());
        long fftFirst = countPaths("svr", "fft", new HashMap<>())
                * countPaths("fft", "dac", new HashMap<>())
                * countPaths("dac", "out", new HashMap<>());

        System.out.println(dacFirst + fftFirst);
    }

    private long countPaths(String from, String to, Map<String, Long> memo) {
        if (from.equals(to)) {
            return 1;
        }

        if (memo.containsKey(from)) {
            return memo.get(from);
        }

        long total = 0;

        for (String next : this.outputs.getOrDefault(from, List.of())) {
            total += countPaths(next, to, memo);
        }

        memo.put(from, total);

        return total;
    }

    private void readInput() {
        File file = new File("src/inputs/day11.txt");

        try {
            this.outputs = new HashMap<>();

            for (String line : Files.readAllLines(file.toPath())) {
                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(":");
                this.outputs.put(parts[0].trim(), List.of(parts[1].trim().split("\\s+")));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

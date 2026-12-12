package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day10 {

    private static final long INFINITY = Long.MAX_VALUE / 4;

    private List<Machine> machines;

    public Day10() {
        readInput();
    }

    public void part1() {
        long total = 0;

        for (Machine machine : this.machines) {
            int best = Integer.MAX_VALUE;

            for (int subset = 0; subset < (1 << machine.buttons.size()); subset++) {
                int lights = 0;

                for (int button = 0; button < machine.buttons.size(); button++) {
                    if ((subset & (1 << button)) != 0) {
                        lights ^= machine.masks.get(button);
                    }
                }

                if (lights == machine.target) {
                    best = Math.min(best, Integer.bitCount(subset));
                }
            }

            total += best;
        }

        System.out.println(total);
    }

    public void part2() {
        long total = 0;

        for (Machine machine : this.machines) {
            total += fewestPresses(machine, machine.joltages, new HashMap<>());
        }

        System.out.println(total);
    }

    private long fewestPresses(Machine machine, int[] target, Map<String, Long> memo) {
        boolean allZero = true;

        for (int value : target) {
            if (value != 0) {
                allZero = false;
                break;
            }
        }

        if (allZero) {
            return 0;
        }

        String key = Arrays.toString(target);

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        long best = INFINITY;
        int buttons = machine.buttons.size();

        for (int subset = 0; subset < (1 << buttons); subset++) {
            int[] remaining = target.clone();
            boolean valid = true;

            for (int button = 0; button < buttons && valid; button++) {
                if ((subset & (1 << button)) == 0) {
                    continue;
                }

                for (int counter : machine.buttons.get(button)) {
                    remaining[counter]--;

                    if (remaining[counter] < 0) {
                        valid = false;
                        break;
                    }
                }
            }

            if (!valid) {
                continue;
            }

            for (int value : remaining) {
                if (value % 2 != 0) {
                    valid = false;
                    break;
                }
            }

            if (!valid) {
                continue;
            }

            for (int i = 0; i < remaining.length; i++) {
                remaining[i] /= 2;
            }

            long rest = fewestPresses(machine, remaining, memo);

            if (rest < INFINITY) {
                best = Math.min(best, Integer.bitCount(subset) + 2 * rest);
            }
        }

        memo.put(key, best);

        return best;
    }

    private void readInput() {
        File file = new File("src/inputs/day10.txt");
        Pattern buttonPattern = Pattern.compile("\\(([\\d,]+)\\)");

        try {
            this.machines = new ArrayList<>();

            for (String line : Files.readAllLines(file.toPath())) {
                if (line.isBlank()) {
                    continue;
                }

                String diagram = line.substring(line.indexOf('[') + 1, line.indexOf(']'));
                int target = 0;

                for (int i = 0; i < diagram.length(); i++) {
                    if (diagram.charAt(i) == '#') {
                        target |= 1 << i;
                    }
                }

                List<int[]> buttons = new ArrayList<>();
                List<Integer> masks = new ArrayList<>();
                Matcher matcher = buttonPattern.matcher(line);

                while (matcher.find()) {
                    int[] counters = Arrays.stream(matcher.group(1).split(",")).mapToInt(Integer::parseInt).toArray();
                    int mask = 0;

                    for (int counter : counters) {
                        mask |= 1 << counter;
                    }

                    buttons.add(counters);
                    masks.add(mask);
                }

                String joltageText = line.substring(line.indexOf('{') + 1, line.indexOf('}'));
                int[] joltages = Arrays.stream(joltageText.split(",")).mapToInt(Integer::parseInt).toArray();

                this.machines.add(new Machine(target, buttons, masks, joltages));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private record Machine(int target, List<int[]> buttons, List<Integer> masks, int[] joltages) {
    }
}

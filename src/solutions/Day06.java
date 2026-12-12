package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day06 {

    private List<String> rows;
    private String operators;
    private int width;

    public Day06() {
        readInput();
    }

    public void part1() {
        long total = 0;

        for (int[] problem : findProblems()) {
            List<Long> numbers = new ArrayList<>();

            for (String row : this.rows) {
                String digits = row.substring(problem[0], problem[1]).trim();

                if (!digits.isEmpty()) {
                    numbers.add(Long.parseLong(digits));
                }
            }

            total += solve(numbers, operatorOf(problem));
        }

        System.out.println(total);
    }

    public void part2() {
        long total = 0;

        for (int[] problem : findProblems()) {
            List<Long> numbers = new ArrayList<>();

            for (int column = problem[1] - 1; column >= problem[0]; column--) {
                StringBuilder digits = new StringBuilder();

                for (String row : this.rows) {
                    if (row.charAt(column) != ' ') {
                        digits.append(row.charAt(column));
                    }
                }

                if (!digits.isEmpty()) {
                    numbers.add(Long.parseLong(digits.toString()));
                }
            }

            total += solve(numbers, operatorOf(problem));
        }

        System.out.println(total);
    }

    private List<int[]> findProblems() {
        List<int[]> problems = new ArrayList<>();
        int start = 0;

        for (int column = 0; column <= this.width; column++) {
            if (column == this.width || isEmptyColumn(column)) {
                if (column > start) {
                    problems.add(new int[]{start, column});
                }

                start = column + 1;
            }
        }

        return problems;
    }

    private boolean isEmptyColumn(int column) {
        for (String row : this.rows) {
            if (row.charAt(column) != ' ') {
                return false;
            }
        }

        return this.operators.charAt(column) == ' ';
    }

    private char operatorOf(int[] problem) {
        return this.operators.substring(problem[0], problem[1]).trim().charAt(0);
    }

    private long solve(List<Long> numbers, char operator) {
        long result = operator == '*' ? 1 : 0;

        for (long number : numbers) {
            result = operator == '*' ? result * number : result + number;
        }

        return result;
    }

    private String pad(String line) {
        return line + " ".repeat(this.width - line.length());
    }

    private void readInput() {
        File file = new File("src/inputs/day06.txt");

        try {
            List<String> data = new ArrayList<>(Files.readAllLines(file.toPath()));

            while (!data.isEmpty() && data.getLast().isBlank()) {
                data.removeLast();
            }

            this.width = 0;

            for (String line : data) {
                this.width = Math.max(this.width, line.length());
            }

            this.rows = new ArrayList<>();

            for (int i = 0; i < data.size() - 1; i++) {
                this.rows.add(pad(data.get(i)));
            }

            this.operators = pad(data.getLast());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

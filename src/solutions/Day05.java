package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day05 {

    private List<String> ranges;
    private List<String> ingredientsIds;

    private List<Range> rangesForPart2;
    static class Range {
        long start, end;
        public Range(long start, long end) {
            this.start = start;
            this.end = end;
        }
    }

    public Day05() {
        ranges = new ArrayList<>();
        rangesForPart2 = new ArrayList<>();
        ingredientsIds =  new ArrayList<>();

        readInput();
    }

    public void part1() {
        int ingredientsFresh = 0;

        for(String id: this.ingredientsIds) {
            if(determinateIfIngredientIsFresh(id)) {
                ingredientsFresh++;
            }
        }

        System.out.println(ingredientsFresh);
    }

    public void part2() {
        rangesForPart2.sort(Comparator.comparingLong(r -> r.start));

        long total = 0;

        long currentStart = rangesForPart2.getFirst().start;
        long currentEnd   = rangesForPart2.getFirst().end;

        for (int i = 1; i < rangesForPart2.size(); i++) {
            Range r = rangesForPart2.get(i);

            if (r.start <= currentEnd + 1) {
                currentEnd = Math.max(currentEnd, r.end);

            } else {
                total += (currentEnd - currentStart + 1);
                currentStart = r.start;
                currentEnd = r.end;
            }
        }

        total += (currentEnd - currentStart + 1);

        System.out.println(total);
    }

    private boolean determinateIfIngredientIsFresh(String id) {
        for(String range: this.ranges) {
            String[] rangesSplited = range.split("-");

            if(isBetweenRanges(id, rangesSplited[0], rangesSplited[1])){
                return true;
            }
        }

        return false;
    }

    private boolean isBetweenRanges(String id, String minRange, String maxRange) {
        long idNum = Long.parseLong(id);
        long minRangeNum = Long.parseLong(minRange);
        long maxRangeNum = Long.parseLong(maxRange);

        return idNum >= minRangeNum && idNum <= maxRangeNum;
    }

    private void readInput() {
        File file = new File("src/inputs/day05.txt");

        try {
            List<String> data = Files.readAllLines(file.toPath());

            boolean ids = false;

            for(String line: data) {
                if(line.isEmpty()){
                    ids = true;
                    continue;
                }

                if(ids) {
                    this.ingredientsIds.add(line);
                }else {
                    this.ranges.add(line);

                    String[] split = line.split("-");
                    Range range = new Range(Long.parseLong(split[0]), Long.parseLong(split[1]));
                    rangesForPart2.add(range);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

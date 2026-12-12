package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day02 {
    private List<String> input;

    public Day02() {
        readInput();
    }

    public void part1() {
        List<Long> invalidIds = new ArrayList<>();

        for(String id: input) {
            isValidId(id, invalidIds, false);
        }

        long response = 0;
        for(Long id: invalidIds) {
            response += id;
        }

        System.out.println(response);
    }

    public void part2() {
        List<Long> invalidIds = new ArrayList<>();

        for(String id: input) {
            isValidId(id, invalidIds, true);
        }

        long response = 0;
        for(Long id: invalidIds) {
            response += id;
        }

        System.out.println(response);
    }

    private void isValidId(String id, List<Long> invalidIds, boolean part2) {
        String[] idSeparated = id.split("-");
        long firstPart = Long.parseLong(idSeparated[0]);
        long secondPart = Long.parseLong(idSeparated[1]);

        for(long i = firstPart; i <= secondPart; i++){
            if(!part2 && checkIfNumIsRepeated(String.valueOf(i))) {
                invalidIds.add(i);
                continue;
            }

            if(part2 && checkIfNumIsRepeatedForPart2(String.valueOf(i))) {
                invalidIds.add(i);
            }
        }
    }

    private boolean checkIfNumIsRepeated(String num) {
        if(num.length() % 2 != 0) {
            return false;
        }

        return num.substring(0, num.length() / 2).equals(num.substring(num.length() / 2));
    }

    private boolean checkIfNumIsRepeatedForPart2(String num) {
        int length = num.length();

        for (int seqLen = 1; seqLen <= length / 2; seqLen++) {

            if (length % seqLen != 0) continue;

            String seq = num.substring(0, seqLen);
            StringBuilder repeated = new StringBuilder();

            int times = length / seqLen;
            for (int i = 0; i < times; i++) {
                repeated.append(seq);
            }

            if (repeated.toString().equals(num)) {
                return true;
            }
        }

        return false;
    }

    private void readInput() {
        File file = new File("src/inputs/day02.txt");

        try {
            List<String> data = Files.readAllLines(file.toPath());

            String[] dataSeparated = data.getFirst().split(",");
            this.input = Arrays.stream(dataSeparated).toList();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Day03 {
    private List<String> input;

    public Day03(){
        readInput();
    }

    public void part1() {
        int response = 0;
        for(String batteries: input) {
            response += calculateLargestPossibleJoltage(batteries);
        }
        System.out.println(response);
    }

    public void part2() {
        long response = 0;
        for(String batteries: input) {
           response += calculateLargestPossibleJoltage2(batteries);
        }
        System.out.println(response);
    }

    private int calculateLargestPossibleJoltage(String batteries) {
        char[] batteriesInCharArray = batteries.toCharArray();

        String pair = "";

        for(int i = 0; i < batteriesInCharArray.length; i++) {
            for(int j = i + 1; j < batteriesInCharArray.length; j++) {
                String auxPair = String.valueOf(batteriesInCharArray[i]) + String.valueOf(batteriesInCharArray[j]);

                if(pair.isEmpty()){
                    pair = auxPair;
                    continue;
                }

                if(Integer.parseInt(auxPair) > Integer.parseInt(pair)) {
                    pair = auxPair;
                }
            }
        }
        return Integer.parseInt(pair);
    }

    private long calculateLargestPossibleJoltage2(String batteries) {
        char[] batteriesInCharArray = batteries.toCharArray();

        int totalBatteries = batteries.length();
        int toRemove = totalBatteries - 12;

        Deque<Character> stack = new ArrayDeque<>();

        for (char newNum : batteriesInCharArray) {

            // Si el ultimo numero de la cola es menor al nuevo, lo sacamos
            while (!stack.isEmpty() && toRemove > 0 && stack.peekLast() < newNum) {
                stack.pollLast();
                toRemove--;
            }

            stack.addLast(newNum);
        }

        // Si ya se termino la secuencia y todavia podemos borrar, borramos
        while (toRemove > 0) {
            stack.pollLast();
            toRemove--;
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (char c : stack) {
            if (count < 12) {
                sb.append(c);
                count++;
            } else break;
        }

        return Long.parseLong(sb.toString());
    }

    private void readInput() {
        File file = new File("src/inputs/day03.txt");

        try {
            this.input = Files.readAllLines(file.toPath());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

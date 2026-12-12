package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Day01 {
    private List<String> input;
    private int indexDial = 50;

    private int timesDialOnZeroForPart2 = 0;

    public Day01() {
        readInput();
    }

    public void part1And2() {
        int timesDialOnZero = 0;

        for(String rotation: this.input) {
            int knowDirectionOfRotation = knowDirectionOfRotation(rotation);
            int clicks = knowClicks(rotation);

            if(knowDirectionOfRotation > 0){
                moveRight(clicks);
            } else {
                moveLeft(clicks);
            }

            if(indexDial == 0) {
                timesDialOnZero++;
            }
        }

        System.out.println(timesDialOnZero);
        System.out.println( timesDialOnZeroForPart2);
    }

    private void moveRight(int clicks) {
        for(int i = 0; i < clicks; i++) {
            indexDial++;
            if(indexDial == 100) {
                timesDialOnZeroForPart2++;
                indexDial = 0;
            }
        }
    }

    private void moveLeft(int clicks) {
        for(int i = 0; i < clicks; i++) {
            indexDial--;

            if(indexDial == 0) {
                timesDialOnZeroForPart2++;
            }

            if(indexDial < 0) {
                indexDial = 99;
            }
        }
    }

    private int knowClicks(String rotation) {
        return Integer.parseInt(rotation.substring(1));
    }

    private int knowDirectionOfRotation(String rotation) {
        return rotation.contains("R") ? 1 : -1;
    }

    private void readInput() {
        File file = new File("src/inputs/day01.txt");

        try {
            this.input = Files.readAllLines(file.toPath());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

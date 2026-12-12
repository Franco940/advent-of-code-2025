package solutions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day04 {
    private static final int DIMENSION = 139;
    private char[][] map;

    public Day04() {
        readInput();
    }

    public void part1() {
        int accessed = 0;
        for(int i = 0; i < DIMENSION; i++){
            for(int j =0; j < DIMENSION; j++){
                if(this.map[i][j] == '@') {
                    if(checkIfAdjacentAreLessThan4(i, j)) {
                        accessed++;
                    }
                }
            }
        }

        System.out.println(accessed);
    }

    public void part2() {
        int removed = 0;

        while(true) {
            List<String> toDelete = new ArrayList<>();

            for (int i = 0; i < DIMENSION; i++) {
                for (int j = 0; j < DIMENSION; j++) {
                    if (this.map[i][j] == '@') {
                        if (checkIfAdjacentAreLessThan4(i, j)) {
                            toDelete.add(i + "," + j);
                        }
                    }
                }
            }

            if(toDelete.isEmpty()){
                break;
            }

            removed += toDelete.size();
            deleteRolls(toDelete);
        }

        System.out.println(removed);
    }

    private boolean checkIfAdjacentAreLessThan4(int x, int y) {
        int rollsAdjacents = 0;

        if(x - 1 >= 0 && y - 1 >= 0) {
            if(this.map[x-1][y-1] == '@'){
                rollsAdjacents++;
            }
        }

        if(x - 1 >= 0) {
            if(this.map[x-1][y] == '@'){
                rollsAdjacents++;
            }
        }

        if(x - 1 >= 0 && y + 1 < DIMENSION) {
            if(this.map[x-1][y+1] == '@'){
                rollsAdjacents++;
            }
        }

        if(y - 1 >= 0) {
            if(this.map[x][y-1] == '@'){
                rollsAdjacents++;
            }
        }

        if(y + 1 < DIMENSION) {
            if(this.map[x][y+1] == '@'){
                rollsAdjacents++;
            }
        }

        if(x + 1 < DIMENSION && y - 1 >= 0) {
            if(this.map[x+1][y-1] == '@'){
                rollsAdjacents++;
            }
        }

        if(x + 1 < DIMENSION) {
            if(this.map[x+1][y] == '@'){
                rollsAdjacents++;
            }
        }

        if(x + 1 < DIMENSION && y + 1 < DIMENSION) {
            if(this.map[x+1][y+1] == '@'){
                rollsAdjacents++;
            }
        }

        return rollsAdjacents < 4;
    }

    private void deleteRolls(List<String> toDelete) {
        for(String coord: toDelete) {
            int x = Integer.parseInt(coord.split(",")[0]);
            int y = Integer.parseInt(coord.split(",")[1]);

            this.map[x][y] = '.';
        }
    }

    private void readInput() {
        File file = new File("src/inputs/day04.txt");

        try {
            List<String> data = Files.readAllLines(file.toPath());

            this.map = new char[DIMENSION][DIMENSION];

            for(int i = 0; i < DIMENSION; i++) {
                for(int j = 0; j < DIMENSION; j++) {
                    this.map[i][j] = data.get(i).charAt(j);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

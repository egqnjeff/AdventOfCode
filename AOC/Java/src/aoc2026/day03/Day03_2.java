package aoc2026.day03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day03_2 {
    // private static String inputPath = "AOC/Java/resource/2026/Day03/test.txt";
    private static String inputPath = "AOC/Java/resource/2026/Day03/input.txt";

    public static void main(String[] args) throws Exception {
        new Day03_2();
    }

    public Day03_2() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(inputPath));
            List<String> map = new ArrayList<String>();
            for (String line : lines) {
                if(line.startsWith(".") || line.startsWith("#")) {
                    map.add(line);
                } else { 
                    // test has blank line separating maps
                    // process completed map and start a new map
                    countSquares(map);
                    map = new ArrayList<String>();
                }
            }
            countSquares(map);
        } catch (IOException e) {
			e.printStackTrace();
		}
    }

    public int countSquares(List<String> map) {
        int squares = 0;

        char[][] charMap = new char[map.size()][];
        for(int i = 0; i < map.size(); i++) {
            charMap[i] = map.get(i).toCharArray();
        }
        // System.out.println(Arrays.deepToString(charMap));

        for(int x = 0; x < charMap.length - 1; x++) {
            for(int y = 0; y < charMap[x].length - 1; y++) {
                for(int offset = 1; offset < charMap.length; offset++)
                    // offset < Math.min(charMap[x].length - y, charMap.length - x);
                    // offset++)
                {
                    for(int i = 0; i < offset; i++) {
                        int j = offset - i;
                        // System.out.println("Checking x=" + x + " y=" + y + " i=" + i);
                        if(hasTree(charMap, x, y) &&
                            hasTree(charMap, x + i, y + j) &&
                            hasTree(charMap, x + i + j, y + j - i) &&
                            hasTree(charMap, x + j, y - i))
                        {
                            // System.out.println("Counted x=" + x + " y=" + y + " i=" + i);
                            squares++;
                        }
                    }
                }
            }
        }
        System.out.println("Has " + squares);

        return squares;
    }

    public boolean hasTree(char[][] charMap, int x, int y) {
        boolean value = false;
        if(x < charMap.length && x >= 0
            && y < charMap[x].length && y >= 0) {
            value = charMap[x][y] == '#';
        }
        return value;
    }
}

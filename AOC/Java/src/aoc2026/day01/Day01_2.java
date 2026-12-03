package aoc2026.day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01_2 {
    // private static String inputPath = "AOC/Java/resource/2026/Day01/test.txt";
    private static String inputPath = "AOC/Java/resource/2026/Day01/input.txt";
    public static void main(String[] args) throws Exception {
        Map<String, Integer> idMap = new HashMap<String, Integer>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(inputPath));

            for (String line : lines) {
                int count = 0;
                if(idMap.containsKey(line)) {
                    count = idMap.get(line);
                }
                count++;
                idMap.put(line, count);
            }
        } catch (IOException e) {
			e.printStackTrace();
		}
        int min1 = getLeastCommon(idMap);
        int min2 = getLeastCommon(idMap);
        int min3 = getLeastCommon(idMap);
        int result = min1 * min2 * min3;
        System.out.println("Product of 3 least common - " + result);
    }

    public static int getLeastCommon(Map<String, Integer> idMap) {
        int minCount = Integer.MAX_VALUE;
        String minLine = "";
        for (String currentLine : idMap.keySet()) {
            int currentCount = idMap.get(currentLine);
            if(currentCount < minCount) {
                minCount = currentCount;
                minLine = currentLine;
            }
        }
        idMap.remove(minLine);
        return Integer.parseInt(minLine);
    }
 }

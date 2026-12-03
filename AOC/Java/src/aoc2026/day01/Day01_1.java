package aoc2026.day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01_1 {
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
        int max1 = getMostCommon(idMap);
        int max2 = getMostCommon(idMap);
        int max3 = getMostCommon(idMap);
        int result = max1 * max2 * max3;
        System.out.println("Product of 3 most common - " + result);
    }

    public static int getMostCommon(Map<String, Integer> idMap) {
        int maxCount = Integer.MIN_VALUE;
        String maxLine = "";
        for (String currentLine : idMap.keySet()) {
            int currentCount = idMap.get(currentLine);
            if(currentCount > maxCount) {
                maxCount = currentCount;
                maxLine = currentLine;
            }
        }
        idMap.remove(maxLine);
        return Integer.parseInt(maxLine);
    }
 }

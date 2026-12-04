package aoc2026.day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class Day02_2 {
    // private static String inputPath = "AOC/Java/resource/2026/Day02/test.txt";
    private static String inputPath = "AOC/Java/resource/2026/Day02/input.txt";

    char[] waypoints = {'r','o','y','g','b','v'};

    public static void main(String[] args) throws Exception {
        new Day02_2();
    }

    public Day02_2() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(inputPath));

            for (String line : lines) {
                System.out.println("Distance - " + getDistance(line));
            }
        } catch (IOException e) {
			e.printStackTrace();
		}
    }

    public int getDistance(String program) {
        String reordered = reorderProgram(program);
        int distance = 0;
        for(char next : reordered.toCharArray()) {
            distance++;
            while(waypoints[distance % waypoints.length] != next) {
                distance++;
            }
        }
        return distance;
    }

    public String reorderProgram(String program) {
        int[] count = new int[6];
        // System.out.println(program);
        for(char next : program.toCharArray()) {
            boolean found = false;
            int index = 0;
            while(!found) {
                if(waypoints[index] == next) {
                    count[index]++;
                    found = true;
                }
                index++;
            }
        }
        // System.out.println(Arrays.toString(count));
        StringBuilder sb = new StringBuilder();
        for(int i = 6; i > 0; i--) {
            int index = i % 6;
            for(int x = 0; x < count[index]; x++) {
                sb.append(waypoints[index]);
            }
        }
        // System.out.println(sb.toString());
        return sb.toString();
    }
}

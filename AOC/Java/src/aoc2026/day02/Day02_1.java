package aoc2026.day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Day02_1 {
    // private static String inputPath = "AOC/Java/resource/2026/Day02/test.txt";
    private static String inputPath = "AOC/Java/resource/2026/Day02/input.txt";

    char[] waypoints = {'r','o','y','g','b','v'};

    public static void main(String[] args) throws Exception {
        new Day02_1();
    }

    public Day02_1() {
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
        int distance = 0;
        for(char next : program.toCharArray()) {
            distance++;
            while(waypoints[distance % waypoints.length] != next) {
                distance++;
            }
        }
        return distance;
    }
}

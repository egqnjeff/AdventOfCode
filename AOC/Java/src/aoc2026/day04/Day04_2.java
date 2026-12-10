package aoc2026.day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day04_2 {
    // private static String inputPath = "AOC/Java/resource/2026/Day04/test.txt";
    private static String inputPath = "AOC/Java/resource/2026/Day04/input.txt";

    public static void main(String[] args) throws Exception {
        new Day04_2();
    }

    public Day04_2() {
        int instructions = 0;
        try {
            List<String> lines = Files.readAllLines(Paths.get(inputPath));
            String combined = "";
            for (String line : lines) {
                combined += line;
            }
            instructions = getShortestInstruction(combined).length;
        } catch (IOException e) {
			e.printStackTrace();
		}
        System.out.println("Total: " + instructions);
    }

    public char[] getShortestInstruction(String line) {
        char[] barcode = line.toCharArray();
        char[] instruction = null;
        boolean validInstruction = false;
        int len = 1;
        while(len <= barcode.length && !validInstruction) {
            instruction = new char[len];
            Arrays.fill(instruction, '?');
            int i = 0;
            validInstruction = true;
            while(i < barcode.length && validInstruction) {
                int offset = i % len;
                if(barcode[i] != instruction[offset]) {
                    if(instruction[offset] == '?') {
                        instruction[offset] = barcode[i];
                    } else if(barcode[i] != '?') {
                        validInstruction = false;
                    }
                }
                i++;
            }
            len++;
        }
        System.out.println(barcode);
        System.out.println(instruction);
        System.out.println(instruction.length);

        return instruction;
    }
}

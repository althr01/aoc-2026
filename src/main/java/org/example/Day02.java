package org.example;


public class Day02 {
    public static void main(String[] args) {
        String input = Input.readLines("/day02.txt").getFirst();

        partOne(input);
        partTwo(input);
    }

    public static void partOne(String input) {
        String pattern = "roygbv";
        int position = 0;
        int total = 0;

        for (int i = 0; i < input.length(); i++) {
            int target = pattern.indexOf(input.charAt(i));
            int distance = (target - position + 6) % 6;

            if (distance == 0) {
                distance = 6;
            }
            total += distance;
            position = target;
        }
        System.out.println(total);
    }

    public static void partTwo(String input) {
        String pattern = "roygbv";

        int[] count = new int[6];
        for (char c : input.toCharArray()) {
            count[pattern.indexOf(c)]++;
        }

        int position = 0;
        int total = 0;

        for (int i = 0; i < input.length(); i++) {
            for (int distance = 6; distance >= 1; distance--) {
                int target = (position + distance) % 6;

                if (count[target] > 0) {
                    count[target]--;
                    total += distance;
                    position = target;
                    break;
                }
            }
        }
        System.out.println(total);
    }
}

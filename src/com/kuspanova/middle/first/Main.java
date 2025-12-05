package com.kuspanova.middle.first;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        String inputString = input.replaceAll("[^\\p{L}\\s]", "");
        List<String> inputList = List.of(inputString.split(" "));
        Set<String> inputSet = new HashSet<>(inputList);
        for (String elem : inputSet) {
            System.out.println(elem + " [" + Collections.frequency(inputList, elem) + "]");
        }
    }
}

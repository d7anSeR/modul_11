package com.kuspanova.middle.second;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputNumbers = scan.nextLine();
        List<String> inputList = List.of(inputNumbers.split(" "));
        Set<String> setNumbers = new HashSet<>(inputList);
        System.out.println("Кол-во введенных различных цифр: " + setNumbers.size());
    }
}

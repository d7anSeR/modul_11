package com.kuspanova.hard.first;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String first = scan.nextLine().replaceAll("[^0-9\\s]", "");
        Set<Integer> set1 = new HashSet<>();
        for (String s : first.trim().split("\\s+")) {
            set1.add(Integer.parseInt(s));
        }

        String second = scan.nextLine().replaceAll("[^0-9\\s]", "");
        Set<Integer> set2 = new HashSet<>();
        for (String s : second.trim().split("\\s+")) {
            set2.add(Integer.parseInt(s));
        }

        set1.removeAll(set2);

        System.out.println(set1);
    }
}


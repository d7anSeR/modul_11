package com.kuspanova.middle.fourth;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String countriesString = scan.nextLine();
        String countries = countriesString.replaceAll("[^\\p{L}\\s]", "");
        List<String> listCountries = List.of(countries.split(" "));
        SortedSet<String> sortedSet = new TreeSet<>(listCountries);
        List<String> listCountriesFinal = new LinkedList<>(sortedSet);
        String flag = "Греция";
        if (listCountriesFinal.contains(flag)) {
            listCountriesFinal.remove(flag);
            listCountriesFinal.add(0, flag);
        }
        for (String elem : listCountriesFinal) {
            System.out.print(elem);
            if (!elem.equals(listCountriesFinal.getLast())) {
                System.out.print(", ");
            }
        }
    }
}

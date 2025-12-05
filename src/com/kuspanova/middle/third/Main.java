package com.kuspanova.middle.third;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputString = scan.nextLine();
        String inputStringWithoutSign = inputString.replaceAll("[^\\p{L}\\s]", "");
        List<String> listWords = List.of(inputStringWithoutSign.split(" "));
        Set<String> setWords = new HashSet<>(listWords);
        Map<String, Integer> countForWords = new HashMap<>();
        for (String setWord : setWords) {
            countForWords.put(setWord, Collections.frequency(listWords, setWord));
        }
        String mostFrequentWord = null;
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : countForWords.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentWord = entry.getKey();
            }
        }

        System.out.println("Слово, встречающееся чаще всего: " + mostFrequentWord + " [" + maxCount + "]");
    }
}

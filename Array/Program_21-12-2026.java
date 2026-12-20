/*
Question:
Given the string "paarviindd", count the frequency of each character
and display the characters in the order of their first occurrence.
*/

import java.util.*;

class Main {
    public static void main(String[] args) {

        String name = "paarviindd";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < name.length(); i++) {

            char ch = name.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map);
    }
}
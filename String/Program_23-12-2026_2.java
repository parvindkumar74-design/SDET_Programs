/*
Question:
Given a string, remove duplicate characters and return the remaining characters
in the order of their first occurrence.

Sample Input:
"programming"

Sample Output:
"progamin"
*/

import java.util.*;
class Main {
    public static void main(String[] args) {
        String s="programming";
        Set<Character>set = new LinkedHashSet<>();
        for(int i=0;i<s.length();i++)
        {
            set.add(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for(char ch: set)
            sb.append(ch);
        System.out.println(sb.toString());
    }
}
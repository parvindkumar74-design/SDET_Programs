/*
Question:
Given a string, find and print every character that appears more than once
along with its frequency. Characters should be displayed in the order of their
first occurrence.

Sample Input:
"abc"

Sample Output:
No duplicate found

Sample Input:
"programming"

Sample Output:
r 2
g 2
m 2
*/

import java.util.*;
class Main {
    public static void main(String[] args) {
        String s= "abc";
        boolean found=false;
        Map<Character, Integer>map= new LinkedHashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        for(Map.Entry<Character, Integer>entry : map.entrySet())
        {
            if(entry.getValue()>1){
                System.out.println(entry.getKey()+" "+entry.getValue());
                found=true;
            }
        }
        if(!found)
            System.out.println("No duplicate found");

    }
}
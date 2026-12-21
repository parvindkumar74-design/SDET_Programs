/*
Question:
Given a string, find the first character that does not repeat.

Sample Input:
"swiss"

Sample Output:
'w'

Constraints:
- The input string is not empty.
- Character order should be preserved.
*/

import java.util.*;

class FirstNonRepeatingCharacter
{
    public static void main(String[] args)
    {
        String str = "swiiss";
        boolean flag=false;
        Map<Character, Integer> map = new LinkedHashMap<>();

        for(int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character, Integer>entry : map.entrySet())
        {
            if(entry.getValue()==1){
                System.out.println(entry.getKey()+" "+entry.getValue());
                flag=true;
                break;
            }
        }
        if(!flag)
            System.out.println("No non-repeating charecter found");
    }
}
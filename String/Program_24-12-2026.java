/*
Question:
Given a sentence, find and print the word with the maximum length.
If multiple words have the same maximum length, print the first one.

Sample Input:
"Java Selenium Automation Testinggggggg"

Sample Output:
"Testinggggggg"
*/

class Main {
    public static void main(String[] args) {
        String str = "Java Selenium Automation Testinggggggg";
        String [] words = str.split(" ");
        int max=0, index=0;
        for(int i=0;i<words.length;i++)
        {
            if(words[i].length()>max){
                max=words[i].length();
                index=i;
            }

        }
        System.out.println(words[index]);
    }
}
// Reverse the word like : "Hello Ro" to --> "olleH oR"

import java.util.Scanner;

public class ReverseTheWord2 
{

   public static void main (String[] args)
   {
     String sentence;
     Scanner in = new Scanner(System.in);
     System.out.print("Please enter a sentence : ");
     sentence = in.nextLine();

     String result = reversedTheWord(sentence);
     System.out.println("Output:["+result+"]");

   }


    public static String reversedTheWord(String str)
    {
       if(str == null || str.length() == 0)
       {
         return str;
       }

       StringBuilder result = new StringBuilder();
       StringBuilder word = new StringBuilder();
 
       for(int i = 0; i < str.length(); i++)
       {
         char ch = str.charAt(i);
         if(ch != ' ')
         {
           word.append(ch);
         }
         else  
         {
           result.append(word.reverse());
           word.setLength(0);
           result.append(ch);
         }
       }

       result.append(word.reverse());
       return result.toString();
    }
 
}
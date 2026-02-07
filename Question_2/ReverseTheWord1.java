// Reverse the word in sentence
// ex : - "I Love Java" to "Java Love I"

import java.util.Scanner;

public class ReverseTheWord1 
{

   public static void main (String[] args) 
   {
      String sentence;
      Scanner in = new Scanner(System.in);
      System.out.print("Please Enter Sentence : ");
      sentence = in.nextLine();
      
     String[] words = sentence.split(" ");

     for(int i = words.length-1; i >= 0; i--)
     {
       System.out.print(words[i]+" "); 
     }

   }

}
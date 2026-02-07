// Program for find the first non-repeating character in the string for all the cases

import java.util.Scanner;

public class FirstNonRepeatedChar 
{
   public static void main (String[] args)
   {
       String str;
       Scanner sc = new Scanner(System.in);
       System.out.print("Please Enter String : ");
       str = sc.nextLine();

       if(str == null || str.length() == 0)
       { 
        System.out.print("Please Enter Valid String : ");
       }     

       int[] freq = new int[256];
       
       for(int i = 0; i < str.length(); i++)
       {
          freq[str.charAt(i)]++;
       }

       for(int i = 0; i < str.length(); i++)
       {
          if(freq[str.charAt(i)] == 1)
          {
            System.out.println(str.charAt(i));
            return;  
          }
       }
   }
}
// WAP to check whether the given string is palindrome or not 

import java.util.Scanner;

public class CheckPalindrome
{
   public static void main (String[] args)
   {

      String str;
      Scanner in = new Scanner(System.in);
      System.out.print("Please Enter String : ");
      str = in.nextLine();
      
      System.out.println(arePalindrome(str));
     
   }

   public static boolean arePalindrome(String s)
   {
       s = cleanString(s);
       int left = 0;
       int right = s.length()-1;

       while(left < right)
       {
          if(s.charAt(left) != s.charAt(right))
          {
            return false;
          }

          left++;
          right--;
       }

       return true;
   }

   private static String cleanString(String s)
   {
       StringBuilder sb = new StringBuilder();
       for(char ch : s.toCharArray())
       {
          if(Character.isLetterOrDigit(ch))
          {
             sb.append(Character.toLowerCase(ch));
          }
       }
       
       return sb.toString();
   }
}
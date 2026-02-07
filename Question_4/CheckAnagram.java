// write a program to check whether the two strings are anagram or not

public class CheckAnagram 
{

   public static void main (String[] args)
   {
      String str1 = "madam";
      String str2 = "damma";

      System.out.println(areAnagram(str1,str2));
   }

   public static boolean areAnagram(String s1, String s2)
   {
       s1 = cleanString(s1);
       s2 = cleanString(s2);

       if(s1.length() != s2.length())
       {
         return false;
       }

       int[] freq = new int[256];

       for(int i = 0; i < s1.length(); i++)
       {
           freq[s1.charAt(i)]++;
           freq[s2.charAt(i)]--;
       }

       for(int count : freq)
       {
         if(count != 0)
         {
            return false;
         }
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
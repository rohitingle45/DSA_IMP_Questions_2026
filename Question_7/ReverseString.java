// WAP to reverse a given string

import java.util.Scanner;

public class ReverseString
{
  public static void main (String[] args)
  {

    String str;
    Scanner in = new Scanner(System.in);
    System.out.print("Please Enter String : ");
    str = in.nextLine();
    
    if(str == null || str.length() == 0)
    {
      System.out.println("Invalid Input");
    }
    
    String reverseString = new StringBuilder(str).reverse().toString();
    System.out.println(reverseString); 
  }
}
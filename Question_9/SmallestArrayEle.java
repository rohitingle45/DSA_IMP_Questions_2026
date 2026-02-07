// WAP to find Smallest element from the array

import java.util.Scanner;

public class SmallestArrayEle
{
 
    public static void main (String[] args)
    {

      Scanner in = new Scanner(System.in);
      System.out.print("Please Enter Array Size : ");
      int n = in.nextInt();
      
      int[] arr = new int[n];     
 
      if(n <= 0)
      {
       System.out.println("Invalid Input");
      }

      for(int i = 0; i < n; i++)
      {
        System.out.print("Enter Array Element : ");
        arr[i] = in.nextInt();
        System.out.println();
      }

      int min = arr[0];

      for(int i = 0; i < n; i++)
      {
        if(arr[i] < min)
        {
           min = arr[i];
        }
      }

      System.out.println(min);
    }
 
}
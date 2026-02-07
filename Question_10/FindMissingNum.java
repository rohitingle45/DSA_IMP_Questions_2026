// WAP to find missing number from the array

public class FindMissingNum
{
 
    public static void main (String[] args)
    {

      int[] arr1 = {1,2,3,5};
      System.out.println(findMissingNumber(arr1));

    }
    
    public static int findMissingNumber(int[] arr)
    {
      /* if(arr == null || arr.length() == 0) 
      {
         System.out.println("Invalid Array");
      } */
      
      int n = arr.length+1;
      
      long expectedSum = (long) n*(n+1)/2;
      int actualSum = 0;

      for(int num : arr)
      {
         actualSum += num;
      } 

      return (int) (expectedSum - actualSum);     
    }
}
// Retrive the string digit from the string number and return the max value

public class RetriveAndReturnMax 
{

  public static void main (String[] args)
  {

    String n = "1231";
    char digit = '1';
    int max = Integer.MIN_VALUE;

    for(int i = 0; i < n.length(); i++)
    {
       if(n.charAt(i) == digit)
       {
         String temp = n.substring(0,i) + n.substring(i+1);
         int value = Integer.parseInt(temp);
         if(value > max)
         {
           max = value;
         }
       }
    }

    System.out.println(String.valueOf(max));
  }

} 
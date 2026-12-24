import java.util.*;
class sumofdigit 
{
    public static void main ( String args [])
    {
        int n , rem , sum =0 ;
        System.out.println ( " enter a number ");
        Scanner obj = new Scanner ( System.in);
        n = obj.nextInt();
          do 
          {
            rem = n% 10 ;
            sum = sum + rem ;
            n = n/10 ;

          } 
          while ( n>0);
          System.out.println(" sum of digit is " + sum);
            }
}
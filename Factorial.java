import java.util.*;
class Factorial
{
    public static void main(String args[])
    {
        int i, n , ans = 1 ;
        System.out.println(" Enter a number");
        Scanner obj = new Scanner ( System.in);
        n = obj.nextInt();
        for ( i=1 ; i <= n ; i++)
        {
            ans = ans*i ;
            {
                System.out.println("Factorial = " + ans);
            }    
            
            
        }
    }
}
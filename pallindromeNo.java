import java.util.*;
class pallindromeNo
{
    public static void main ( String args [])
    {
        int n , rem ,sum=0 , temp ;
        System.out.println( " Enter a number ");
        Scanner obj = new Scanner ( System.in );
        n = obj.nextInt();
        temp = n ;
        do 
        {
            rem = n%10 ;
            sum = ( sum*10) + rem ;
            n = n/10 ;

        }
        while ( n>0);
        if ( temp == sum )
        {
            System.out.println(" Pallindrome number ");
        }
        else
        {
            System.out.println(" Not a pallindrome number ");
        }
    }
}
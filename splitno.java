import java.util.*;
class splitno
{
    public static void main ( String args [])
    {
        int n, rem ;
        System.out.println(" Enter a number ");
        Scanner obj = new Scanner ( System.in );
        n = obj.nextInt();
        do 
        {
            rem = n % 10 ;
            System.out.println(" split number is =" + rem) ;
            n= n/10 ;
        }
        while (n>0);
    }
}
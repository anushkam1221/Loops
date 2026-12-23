import java.util.*;
class Fibonacciseries
{
    public static void main ( String args [])
    {
        int i,n,a,b,c;
        a=0;
        b=1;
        System.out.println("Enter a number");
        Scanner obj = new Scanner ( System.in);
        n = obj.nextInt();
        for ( i=0; i<n ; i++)
        { 
             c = a+b ;
             a=b ;
             b=c ;
             System.out.println(c);
        }
    }
}
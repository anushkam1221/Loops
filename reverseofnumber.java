import java.util.*;
class reverseofnumber
{
    public static void main ( String args [])
    {
        int n, rem ,sum=0; 
        System.out.println("enter the number");
        Scanner obj = new Scanner ( System.in);
        n= obj.nextInt();
        do
        {
            rem = n%10 ;
            sum = sum*10 + rem;
            n = n/10 ;

        }
        while(n>0);
        System.out.println("the reverse of a number is " + sum ) ;
            }
}
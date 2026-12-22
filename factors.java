import java.util.*;
class table
{
    public static void main(String args [])
    {
        int i,n;
        System.out.println("Enter a number ");
        Scanner obj = new Scanner (System.in);
        n = obj.nextInt();
        for ( i=1 ; i<=n; i++)
        {
            if (n%i ==0 )
            {
             System.out.println("Factor of " + n + " is " + i);
            }
        }
    }
}
import java.util.*;
class table
{
    public static void main(String args [])
    {
        int i,n;
        System.out.println("Enter a number ");
        Scanner obj = new Scanner (System.in);
        n = obj.nextInt();
        for ( i=1 ; i<=10 ; i++)
        {
            System.out.println(n + " x " + i + "="  + n*i);

        }
    }
}
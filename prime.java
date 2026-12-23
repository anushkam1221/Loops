import java.util.*;
class prime
{
  public static void main (String args [] )
  {
    int n,i,count=0;
    System.out.println("Enter a number");
    Scanner obj = new Scanner(System.in);
    n=obj.nextInt();
    for(i=2; i<n ; i++)
    {
        if (n%i==0)
        {
            count++ ;
        }
    }
    if(count == 0)
    {
        System.out.println("prime number");

    }
    else
    {
        System.out.println(" Not a prime number");
    }
  }
}
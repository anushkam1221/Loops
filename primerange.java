
class primerange
{
    public static void main (String args [])
    {
        int n,i,count=0;
        for (n=100 ; n>=2 ; n--)
        { 
            count =0 ;
            for (i=2 ; i<n ; i++)
            {
                if ( n%i == 0)
                {
                    count ++ ;
                }
                if ( count == 0)
                {
                    System.out.println(n);
                }
            }
        }
    }
}
import java.util.Scanner;
class Smallest_Subarray
{
    public static int maxsum(int []a,int x)
    {
        int start=0;
        long sum=0;
        int minlength=Integer.MAX_VALUE;
        for (int end=0;end<a.length;end++)
        {
            sum=sum+a[end];
        
    
        while(sum>x)
        {
               int length = end-start+1;
               minlength=Math.min(minlength,length);
               sum=sum-a[start];
               start++;

        }}
        return minlength;
    }
    public static void main(String [] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n:");
    int n=sc.nextInt();
    sc.nextLine();
    int [] a=new int[n];
    System.out.println("Enter array:");
    for(int i=0;i<a.length;i++)
    {
        a[i]=sc.nextInt();
    }
    System.out.println("Enter k:");
    int k=sc.nextInt();
    int res= maxsum(a,k);
    System.out.println("Result:"+res);
    sc.close();
}
 
}
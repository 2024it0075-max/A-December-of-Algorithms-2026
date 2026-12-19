import java.util.Scanner;
class SortString
{
    public static String[] sort(String []s)
    {   int max=s[0].length();
        for(int j=1;j<s.length;j++)
        {
            if(s[j].length()>max)
            {
                max=s[j].length();
            }
        }
        int []res=new int[max+1];
        for(int i=0;i<s.length;i++){
        res[s[i].length()]++;

    }
    for(int i=1;i<res.length;i++)
    {
        res[i]=res[i]+res[i-1];
    }
   String [] output=new String[s.length];
   for(int k=s.length-1; k >=0;k--)
   {
            int len = s[k].length();

            output[res[len] - 1] = s[k];

            res[len]--;
    }
    return output;
}
public static void main(String [] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n:");
    int n=sc.nextInt();
    sc.nextLine();
    String [] a=new String[n];
    System.out.println("Enter array:");
    for(int i=0;i<a.length;i++)
    {
        a[i]=sc.nextLine();
    }
    String []result=sort(a);
    System.out.println("Result:");
   for (int i = 0; i < result.length; i++) {
    System.out.println(result[i]);
}

}}
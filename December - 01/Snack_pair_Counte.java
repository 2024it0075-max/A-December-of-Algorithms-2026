import java.util.Scanner;
class Snack_pair_Counter{
public static int find_pair(int []a,int target)
{  int []res=new int[2001];
    int count=0;
    for(int j=2;j<a.length;j++)
    {
       res[a[j-2]+1000]++;
       int req =target-a[j];
       if(req>=-1000 && req<=1000)
       {
        count=count+res[req+1000];
       }

    }
   

   
    return count;

}
public static void main(String [] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n:");
    int n=sc.nextInt();
    int [] a=new int[n];
    System.out.println("Enter array:");
    for(int i=0;i<a.length;i++)
    {
        a[i]=sc.nextInt();
    }
    System.out.println("Enter target:");
    int target =sc.nextInt();
    int result=find_pair(a,target);
    if(result==0){
        System.out.println("NOt found");
    }
    else
    {
        System.out.println("Result:"+result);
    }
    sc.close();
}
}
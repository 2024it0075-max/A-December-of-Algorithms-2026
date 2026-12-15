import java.util.Scanner;
public class frnd_order{
    public static int[] ord(int[] order,int[] friends)
    {
        int []res=new int[friends.length];
        int k=0;
        for(int i=0;i<order.length;i++)
        {
            for(int j=0;j<friends.length;j++)
            {
                if(order[i]==friends[j])
                {
                    res[k++]=order[i];
                    break;
                }

            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of orders:");
        int n=sc.nextInt();
        int []order=new int[n];
        for(int i=0;i<n;i++)
        {
            order[i]=sc.nextInt();
        }
        System.out.println("Enter the number of friends:");
        int m=sc.nextInt();
        int []friends=new int[m];
        for(int i=0;i<m;i++)
        {
            friends[i]=sc.nextInt();
        }
        int [] result= ord(order,friends);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
        sc.close();
}}

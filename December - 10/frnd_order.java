import java.util.Scanner;
public class frnd_order{
    public static int[] ord(int[] order,int[] friends)
    {
        boolean  []res=new boolean[order.length+1];
        int [] result=new int [friends.length];
        int k=0;
        for(int i=0;i<friends.length;i++)
        {
        
            res[friends[i]]=true;
        }

            for(int j=0;j<order.length;j++)
            {
                 int y=order[j];
                 if(res[y] == true)
                {
                    result[k++]=y;
                }

            }
        
        return result;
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
        int [] r= ord(order,friends);
        for(int i=0;i<r.length;i++)
        {
            System.out.print(r[i]+" ");
        }
        sc.close();
}
}

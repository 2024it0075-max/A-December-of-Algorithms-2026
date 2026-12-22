import java.util.*;
class triplesSum
{
    public static int sum(int []a)
    {
        int count=0;
        Arrays.sort(a);
        int n=a.length;
        for(int i=0;i<n-2;i++)
        {   
            if(i>0 && a[i]==a[i-1])
                {
                    continue;
                }
            int start=i+1;
            int end=n-1;
            while(start<end)
            {
                int sum=a[i]+a[start]+a[end];
                if(sum==0)
                {   count++;
                    start++;
                    end--;
                
                while(start<end && a[start]==a[start-1])
                {
                    start++;
                }
                while(start<end && a[end]==a[end+1])
                {
                    end--;
                }}
            
                else if(sum<0)

               {
                start++;
               }
              else
              {
                end--;
              }
        }}
        return count;
    }
     public static void main(String [] args) 
     {
    Scanner sc =new Scanner(System.in);
        System.out.println("Enter length of nums1:");
        int n=sc.nextInt();
        int[] nums1=new int[n];
        System.out.print("a:");
        for(int l=0;l<n;l++){
           nums1[l]=sc.nextInt();
           }
        int res=sum(nums1);
        System.out.print("Result:"+res);        

}}
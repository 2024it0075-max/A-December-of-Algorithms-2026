import java.util.*;
class triflow
{
    public static boolean pattern(int []a)
    {
        int n=a.length;
        int i=0;
        while(i<n-1 && a[i]<a[i+1])
            {
                i++;
            }
            if(i==0)
            {
                return false;
            }
            int dec=i;
            while(i<n-1 && a[i]>a[i+1])
            {
                i++;
            }
            if(dec==i)
            {
                return false;
            }
            int up=i;
             while(i<n-1 && a[i]<a[i+1])
            {
                i++;
            }
            if(i==up)
            {return false;}
        return i==n-1;
        }
         public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter length of a:");
        int n=sc.nextInt();
        int[] nums1=new int[n];
        System.out.print("a:");
        for(int l=0;l<n;l++){
           nums1[l]=sc.nextInt();

        }
        boolean res=pattern(nums1);
         System.out.print("Result:"+res);

}}
import java.util.Scanner;
import java.util.Arrays;
public class median {
   
   
    public static int[] merge(int[] nums1,int [] nums2)     
    { 
        int k=0;
        int [] res=new int[nums1.length+nums2.length];
        for(int i=0;i<nums1.length;i++)
        {
         res[k++]=nums1[i];
        }
        for(int j=0;j<nums2.length;j++)
        {
            res[k++]=nums2[j];
        }
        return res;
    }
     public static void main(String [] args){
    Scanner sc =new Scanner(System.in);
        System.out.println("Enter length of nums1:");
        int n=sc.nextInt();
        int[] nums1=new int[n];
        System.out.print("nums1:");
        for(int l=0;l<n;l++){
           nums1[l]=sc.nextInt();

        }
        System.out.println("Enter length of nums2:");
        int m=sc.nextInt();
        int [] nums2=new int[m];
        System.out.print("nums2:");
        for(int l=0;l<m;l++){
            nums2[l]=sc.nextInt();
           

        }
      int[] res=merge(nums1,nums2);
      Arrays.sort(res);
     double result=medianfind(res);
      System.out.println("answer:"+result);
    }
       public static double medianfind(int []res)
    { 
      if(res.length == 0)
    {
        System.out.println("Both arrays are empty. Median does not exist.");
        return Double.NaN;
    }
      int start=0;
      int end=res.length-1;
      int mid=start+(end-start)/2;
      double ans=0;
      
      if(res.length%2==1)
      {
           ans=res[mid];

      }
      else
      {
        ans=res[mid]+(double)res[mid+1]/2.0;
      }
      return ans;
    }
}

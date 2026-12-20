import java.util.Scanner;
class Kth_element
{
    public static int merge(int []a,int []b,int k){
 

    int i=0;
    int j=0;
    int l=0;
    int ans=0;
   if (k < 1 || k > a.length + b.length) {
    throw new IllegalArgumentException("Invalid k");
}
    while(i<a.length && j<b.length && l<k)
    {   
        if(a[i]<b[j])
        {
            ans=a[i];
            i++;
        }
        else
        {
            ans=b[j];
            j++;
        }
        l++;

    }
    while(i<a.length && l<k)
    {
            ans=a[i];
            i++;
            l++;
    }
    while(j<b.length && l<k)
    {
         ans=b[j];
         j++;
         l++;
    }
    
       return  ans;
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

        int ans=merge(nums1,nums2,5);
        System.out.print("Result:"+ans);

        }
  
}
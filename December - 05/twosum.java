import java.util.*;
class twosum
{
    public static void min(int []a,int t,int d)
    { 
        HashMap <Integer,Integer>map=new HashMap<>();
        for(int j=0;j<a.length;j++)
        {
            if(j-d>=0)
            {
                int i=j-d;
                map.putIfAbsent(a[i],i);
            }
            int r=t-a[j];
            if(map.containsKey(r))
            {
                System.out.println(map.get(r)+" "+j);
                return;
            }}
         System.out.println("-1,-1");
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
        min(nums1,9,3);
            

}}

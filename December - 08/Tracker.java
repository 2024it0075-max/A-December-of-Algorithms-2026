import java.util.Scanner;
class Tracker
{
    public static int[] total(int []a)
    {  
        for(int i=1;i<a.length;i++)
        {
            a[i]=a[i] +a[i-1];
        }
        return a;
    } 
    public static void main(String [] args){
    Scanner sc =new Scanner(System.in);
        System.out.println("Enter length of a:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.print("Array:");
        for(int l=0;l<n;l++){
           a[l]=sc.nextInt();

        }
        int[] res=total(a);
         for(int l=0;l<n;l++)
         {
             System.out.print(res[l]+" ");
         }
         sc.close();
        }

}
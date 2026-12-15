import java.util.Scanner;
class add_digit{
    public static int add(int n)
    {  int s=0;
        while(n>0)
        { 
            int d=n%10;
             s=s+d;
             n=n/10;
        }
       return s;
             
        }
        public static void main(String [] args)
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number:");
            int n=sc.nextInt();
            int res=add(n);
           while(res>=10)
           {
            res=add(res);
           }
           System.out.println("The single digit is "+ res);
            sc.close();
    }
}
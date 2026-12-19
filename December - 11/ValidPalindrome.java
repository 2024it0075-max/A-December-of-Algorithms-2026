import java.util.Scanner;
class ValidPalindrome
{
    public static boolean check(String s,int start,int end)
    {
        int i=start;
        int j=end;
        while(i<j){
        while(i<j && !Character.isLetterOrDigit(s.charAt(i)))
        {
            i++;
        }
        while(i<j && !Character.isLetterOrDigit(s.charAt(j)))
        {
            j--;
        }
        if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j)))
              {
                    return false;
              }
              else{
                i++;
                j--;
              }
        }
        return true;
    }
    public static void main(String [] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter string:");
    String s=sc.nextLine();
    boolean res=check(s,0,s.length()-1);
    if(res==false)
    {
         System.out.println("Invalid");
    }
    else
    {
         System.out.println("Palindrome");
    }
    sc.close();
}}
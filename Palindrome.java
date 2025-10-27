import java.util.Scanner;
public class Palindrome {
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int num =sc.nextInt();
        int reversednum=0;
        int temp=num;
        while(temp>0)
        {
            int remainder=temp%10;
            reversednum=reversednum*10+remainder;
            temp=temp/10;
        }
        System.out.print("reversednum:" +reversednum);
        if(num == reversednum)
        {
            System.out.print("Number is palindrome");
        }
        else{
            System.out.print("Number is not palindrome");
        }
        System.out.println();
    }
    
}

package LabOnline;
import java.util.Scanner;

public class PalindromeNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        if (n < 0)
        {
            System.out.println("Not a Palindrome Number");
        } else
        {
            int temp = n;
            int rev = 0;

            while (temp > 0)
            {
                int rem = temp % 10;
                rev = rev * 10 + rem;
                temp = temp / 10;
            }

            if (rev == n)
            {
                System.out.println("Palindrome Number");
            } else
            {
                System.out.println("Not a Palindrome Number");
            }
        }
    }
}

package LabOnline;
import java.util.Scanner;

public class Practice2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        String octal = "";
        int even = 0;

        if (n == 0)
        {
            octal = "0";
            even = 0;
        } else
        {
            int temp = n;
            while (temp > 0)
            {
                int rem = temp % 8;
                if (rem % 2 == 0)
                {
                    even++;
                }
                octal = rem + octal;
                temp = temp / 8;
            }
        }
        System.out.println("Octal value: " + octal);
        System.out.println("Number of even digits: " + even);
    }
}

package LabOnline;
import java.util.Scanner;

public class ArmstrongNumber1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int temp = n;
        int digits = 0;

        // Step 1: Count total digits
        while (temp > 0)
        {
            digits++;
            temp = temp / 10;
        }

        temp = n;
        int sum = 0;

        // Step 2: Sum each digit raised to the power of total digits
        while (temp > 0)
        {
            int rem = temp % 10;
            sum = sum + (int) Math.pow(rem, digits);
            temp = temp / 10;
        }

        if (sum == n)
        {
            System.out.println("Armstrong Number");
        } else
        {
            System.out.println("Not an Armstrong Number");
        }
    }
}

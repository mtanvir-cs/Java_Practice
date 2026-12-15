package LabOnline;
import java.util.Scanner;

public class ArmstrongNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        int digit = 0;
        int sum = 0;
        int temp = n;
        while (temp > 0)
        {
            digit++;
            temp = temp / 10;
        }
        temp = n;
        while (temp > 0)
        {
            int rem = temp % 10;
            sum = sum + (int) Math.pow(rem, digit);
            temp = temp / 10;
        }
        if (sum == n)
        {
            System.out.println("Armstrong Number");
        } else
        {
            System.out.println("Not Armstrong Number");
        }
    }
}

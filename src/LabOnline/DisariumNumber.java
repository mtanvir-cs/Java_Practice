package LabOnline;
import java.util.Scanner;

public class DisariumNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        int temp = n;
        int digit = 0;
        while (temp > 0)
        {
            digit++;
            temp = temp / 10;
        }
        temp = n;
        int sum = 0;
        int pos = digit;
        while (temp > 0)
        {
            int rem = temp % 10;
            sum = sum + (int) Math.pow(rem, pos);
            pos--;
            temp = temp / 10;
        }
        if (sum == n)
        {
            System.out.println("Disarium Number");
        } else
        {
            System.out.println("Not Disarium Number");
        }
    }
}

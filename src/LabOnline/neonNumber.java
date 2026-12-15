package LabOnline;
import java.util.Scanner;

public class neonNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        int temp = n * n;
        int sum = 0;
        while (temp > 0)
        {
            int rem = temp % 10;
            sum = sum + rem;
            temp = temp / 10;
        }
        if (sum == n)
        {
            System.out.println("Neon Number");
        } else
        {
            System.out.println("Not a Neon Number");
        }
    }
}

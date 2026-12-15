package LabOnline;
import java.util.Scanner;

public class PrimeSum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 2; i <= n; i++)
        {
            int divisor = 0;
            for (int j = 1; j <= i; j++)
            {
                if (i % j == 0)
                {
                    divisor++;
                }
            }

            if (divisor == 2)
            {
                sum = sum + i;
            }
        }

        System.out.println("Sum = " + sum);
    }
}

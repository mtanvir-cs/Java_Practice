package LabOnline;
import java.util.Scanner;

public class StrongNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;
        int count = 0;
        String expression = "";

        while (temp > 0)
        {
            int rem = temp % 10;

            int fact = 1;
            for (int i = 1; i <= rem; i++)
            {
                fact = fact * i;
            }

            sum = sum + fact;

            if (count == 0)
            {
                expression = rem + "!";
            } else
            {
                expression = rem + "! + " + expression;
            }

            count++;
            temp = temp / 10;
        }

        System.out.println(expression + " = " + sum);

        if (sum == n)
        {
            System.out.println("This is a Strong number.");
        } else
        {
            System.out.println("This is not a Strong number.");
        }
    }
}

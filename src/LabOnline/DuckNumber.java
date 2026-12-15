package LabOnline;
import java.util.Scanner;

public class DuckNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        int zeroCount = 0;
        int temp = n;
        while (temp > 0)
        {
            int rem = temp % 10;
            if (rem == 0)
            {
                zeroCount++;
            }
            temp = temp / 10;

        }
        if (zeroCount > 0)
        {
            System.out.println("Contains Zero");
            System.out.println("Duck Number");
        } else
        {
            System.out.println("Does not contain Zero");
            System.out.println("Not a Duck Number");
        }
    }
}

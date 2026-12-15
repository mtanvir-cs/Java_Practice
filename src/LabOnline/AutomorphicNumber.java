package LabOnline;
import java.util.Scanner;

public class AutomorphicNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int square = n * n;
        int temp = n;
        int digits = 0;
        int divisor = 1;

        while (temp > 0)
        {
            digits++;
            divisor = divisor * 10;
            temp = temp / 10;
        }

        System.out.println(n + " * " + n + " = " + square);

        if (square % divisor == n)
        {
            System.out.println("Last " + digits + " digit(s) match.");
            System.out.println("This is an automorphic number.");
        } else
        {
            System.out.println("Last " + digits + " digit(s) do not match.");
            System.out.println("This is not an automorphic number.");
        }
    }
}

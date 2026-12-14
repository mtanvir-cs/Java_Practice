//convert n to binary and count total 0's
package LabOnline;
import java.util.Scanner;

public class Online1_Practice
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        String binary = "";
        int zeroCount = 0;

        if (n == 0)
        {
            binary = "0";
            zeroCount = 1;
        } else
        {
            int temp = n;
            while (temp > 0)
            {
                int rem = temp % 2;
                if (rem == 0)
                {
                    zeroCount++;
                }
                binary = rem + binary;
                temp = temp / 2;
            }
        }
        System.out.println("Binary Value: " + binary);
        System.out.println("Number of 0 in binary equivalent: " + zeroCount);
    }
}


package LabOnline;
import java.util.Scanner;

public class UpperLower
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z')
        {
            System.out.println("Lowercase: " + (char) (ch + 32));
        } else if (ch >= 'a' && ch <= 'z')
        {
            System.out.println("Uppercase: " + (char) (ch - 32));
        } else
        {
            System.out.println("Not an alphabet.");
        }
    }
}

package OOP31_Polymorphism2;
public class Test
{
    static void main()
    {
        //using array and loop in polymorphism to make code efficient
        Shape[] s = new Shape[3];
        s[0] = new Shape();
        s[1] = new Rectangle(10, 20);
        s[2] = new Triangle(10, 20);
        for (int i = 0; i <= 2; i++)
        {
            System.out.println(s[i].area());
        }
    }
}

package OOP31_Polymorphism2;
public class Triangle extends Shape
{
    double base, height;
    Triangle(double base, double height)
    {
        this.base = base;
        this.height = height;
    }
    @Override
    double area()
    {
        System.out.println("Area for triangle: ");
        return .5 * base * height;
    }
}

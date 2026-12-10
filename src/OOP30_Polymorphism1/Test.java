package OOP30_Polymorphism1;
public class Test
{
    static void main()
    {
        //run time polymorphism where we can call subclass method by using superclass reference variable. And compile time polymorphism is just method overloading
        Person p = new Person();
        p.display();
        p = new Teacher();
        p.display();
        p = new Student();
        p.display();
    }
}

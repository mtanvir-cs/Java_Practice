package OOP27_ThisKeyword;
public class Person
{
    String hairColor;
    String name;
    int age;
    Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }
    Person(String name, String hairColor, int age)
    {
        this(name, age);//keyword to call current class instance variable
        this.hairColor = hairColor;
    }
    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Hair Color: " + hairColor);
    }
}

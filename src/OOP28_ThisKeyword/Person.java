package OOP28_ThisKeyword;
public class Person
{
    void message()
    {
        System.out.println("I am message");
    }
    void display()
    {
        this.message();//Keyword to call one method in another method(it is done default by compiler)
        System.out.println("I am display method");
    }
}

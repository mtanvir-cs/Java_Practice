package OOP29_FinalKeyword;
public class University
{
    //use final keyword to make any variable constant
    final String UNIVERSITY_NAME = "AUST";
    final int FEES;//blank final variable
    static final int TOTAL_SEAT;//static blank final variable

    //to initialize blank final variable we have to use constructor
    University()
    {
        FEES = 120000;
    }
    //to initialize static blank final variable we have to use static block
    static
    {
        TOTAL_SEAT = 1200;
    }

    void display()
    {
        System.out.println(UNIVERSITY_NAME);
        System.out.println(FEES);
        System.out.println(TOTAL_SEAT);
    }
}

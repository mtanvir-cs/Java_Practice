package Quiz1_setC;
public class Employee
{
    int id;
    double salary;
    String name, dept;
    static int totalEmployee = 0;
    static String companyName = "Google";

    Employee(int id, double salary, String name, String dept)
    {
        this.id = id;
        this.salary = salary;
        this.name = name;
        this.dept = dept;
        totalEmployee++;
    }
    void increaseSalary(double percentage)
    {
        salary = salary + salary * (percentage / 100);
    }
    void employeeInfo()
    {
        System.out.println("ID: " + id + "Name: " + name + "Department: " + dept + "Salary: " + salary);
    }
    static void companyName()
    {
        System.out.println("Company Name: " + Employee.companyName);
    }
}
class Test
{
    public static void main(String[] args)
    {
        Employee.companyName();
        Employee e1 = new Employee(101, 50000, "Tanvir", "AI/ML");
        Employee e2 = new Employee(102, 60000, "Hossain", "Backend");

        System.out.println("Total Employee: " + Employee.totalEmployee);

        e1.employeeInfo();
        e2.employeeInfo();
        e1.increaseSalary(10);
        e1.employeeInfo();
    }
}


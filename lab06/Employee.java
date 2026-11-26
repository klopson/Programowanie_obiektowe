public abstract class Employee {
    public String name;
    public double baseSalary = 400.0;



    public abstract double calculateSalary();

    public void printPayslip()
    {
        System.out.println(calculateSalary());
    }
}

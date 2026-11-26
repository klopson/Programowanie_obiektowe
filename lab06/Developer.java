public class Developer extends Employee{
    @Override
    public double calculateSalary() {
        return baseSalary + 100.0;
    }
}

public class Developer extends  Employee{


    public Developer(double salary) {
        super(salary);
    }

    @Override
    public double calculateSalary() {
        return getSalary();
    }

}

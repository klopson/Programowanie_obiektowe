public abstract class Shape {

    private String name;

    public abstract double area();

    public Shape(String name) {
        this.name = name;
    }


    public String getName()
    {
        return this.name;
    }
    public void printInformation()
    {
        System.out.printf(
                "%s: %.2f%n",
                this.name,
                this.area()
        );
    }
}

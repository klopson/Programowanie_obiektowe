public class Triangle extends Shape{
    private double radius = 4.0;

    public Triangle(){
        super("Triangle");
        this.radius = radius;
    }

    public double area() {
        return Math.PI
                *this.radius
                *this.radius;
    }
}

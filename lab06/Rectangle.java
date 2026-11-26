public class Rectangle extends Shape{
    private double radius = 44.0;

    public Rectangle(){
        super("Rectangle");
        this.radius = radius;
    }


    public double area() {
        return Math.PI
                *this.radius
                *this.radius;
    }
}

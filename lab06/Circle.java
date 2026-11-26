public class Circle extends Shape{
    private double radius = 2.0;

    public Circle(){
        super("Circle");
        this.radius = radius;
    }


    public double area() {
        return Math.PI
                *this.radius
                *this.radius;
    }


}

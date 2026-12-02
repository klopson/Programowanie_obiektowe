public class Sparrow extends Bird implements Flyable{


    @Override
    public void fly() {
        System.out.println("sparrow flies");
    }

    public void eat(){
        System.out.println("sparrow eats");
    }
}

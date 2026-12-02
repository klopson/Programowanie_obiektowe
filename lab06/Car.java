 public class Car {
    Engine engine = new Engine();
    Gearbox gearbox = new Gearbox();

    public void start(Engine engine){
        System.out.println("Engine started");
    }
}

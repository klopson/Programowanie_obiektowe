public class Invoice implements Printable{

    @Override
    public void print() {
        System.out.println("Invoice");
    }

    public void printHeader() {
        System.out.println("====Invoice====");
    }
}

public class TextDocument implements ReadWrite{
    @Override
    public void read() {
        System.out.println("reading");
    }

    @Override
    public void write() {
        System.out.println("Writing");

    }
}

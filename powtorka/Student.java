public class Student extends Person {

    private int albumNumber;

    public Student(int albumNumber, String name) {
        super(name);
        this.albumNumber = albumNumber;
    }

    @Override
    public void identify() {
        System.out.println(
                getName()
                        + " / "
                        + albumNumber
        );
    }
}
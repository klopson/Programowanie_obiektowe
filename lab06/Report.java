public class Report implements Printable,Exportable,Savable{

    @Override
    public void print() {
        System.out.println("Drukowanie");
    }

    @Override
    public void export() {
        System.out.println("Eksportowanie");
    }

    @Override
    public void save() {
        System.out.println("Zapisywanie");

    }

}

public class Book extends LibraryItem implements Reservable{
    private String author;
    private boolean isReserved = false;

    public Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
    }



    public String getAuthor() {
        return author;
    }

    @Override
    public int getLoanDays() {
        return 30;
    }

    @Override
    public void reserve() {
        System.out.println("Zarezerwowano książke");
        isReserved = true;
    }

    @Override
    public boolean isReserved() {
        return isReserved;
    }
}

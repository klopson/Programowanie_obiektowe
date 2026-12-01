public class BoardGame extends LibraryItem implements Reservable{
    private String genre;
    private boolean isReserved = false;



    public BoardGame(int id, String title, String genre) {
        super(id, title);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }

    @Override
    public void reserve() {
        System.out.println("Zarezerwowano grę planszową");
        isReserved = true;
    }

    @Override
    public boolean isReserved() {
        return isReserved;
    }
}

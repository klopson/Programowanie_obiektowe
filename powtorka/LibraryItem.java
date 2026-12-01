public abstract class LibraryItem {
    private int id;
    private String title;
    private static int numberOfItems;

    public LibraryItem(int id, String title) {

        if(id <= 0) {
            throw new IllegalArgumentException("ale id to nie moze być negatywne");

        }
        else {
            this.id = id;
        }
        if(title != null && !title.isBlank()) {
            this.title = title;
        }
        else {
            throw new IllegalArgumentException("tytuły chyba nie tak działają że są puste");
        }
        numberOfItems++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public abstract int getLoanDays();
    public  String getInformation(){
        return  getTitle() + " - " + getLoanDays() + " dni";
    }
    public static int getNumberOfItems(){
        return numberOfItems;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": "+ getInformation();
    }
}

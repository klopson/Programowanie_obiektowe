public class Library {
    private LibraryItem[] items;

    public Library(LibraryItem[] items) {
        this.items = items;
    }

    public void printLoanInformation(LibraryItem item){
        System.out.println(item.getInformation());
    }
}

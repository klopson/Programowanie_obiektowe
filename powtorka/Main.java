public class Main {
    static void main(String[] args) {
        Account konto = new Account("Szczepan",500.0);
        konto.deposit(250.0);
        System.out.println(konto.getOwner());
        System.out.println(konto.getBalance());
        LibraryItem[] items = {new Book(1,"Rok 1984","George Orwell"),new Magazine(2,"Gazeta Olsztyńska","Olsztyn"),new BoardGame(3,"DixIt","card")};
        for (LibraryItem item : items){
            System.out.println(item);
        }
        System.out.println(LibraryItem.getNumberOfItems());
        Reservable rezerw = new Reservable() {
            private boolean reserved = false;
            @Override
            public void reserve() {
                System.out.println("Zarezerwowano!");
                reserved = true;
            }

            @Override
            public boolean isReserved() {
                return reserved;
            }

        };
        System.out.println(rezerw.isReserved());
        rezerw.reserve();
        System.out.println(rezerw.isReserved());





    }



}


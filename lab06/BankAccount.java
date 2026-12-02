public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public class Transcation {
        String description;
        double amount;

        public Transcation(String description, double amount) {
            this.description = description;
            this.amount = amount;
        }

        public void print(){
            System.out.println("wlasciciel: " + owner + " amount: " + amount);
        }
    }

}

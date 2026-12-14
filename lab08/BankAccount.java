public class BankAccount {
    public double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException{
        if (amount <= 0){
            throw new IllegalArgumentException("kwota musi być wieksza od zera żeby wypłacić");
        }
        if (amount > balance){
            throw new InsufficientFundsException("Brak tylu środków na koncie");
        }
        balance =- amount;
    }
}

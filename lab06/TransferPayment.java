public class TransferPayment implements PaymentMethod{
    public void pay(double amount) {
        amount = amount + 75.0;
    }
}

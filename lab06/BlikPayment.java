public class BlikPayment implements PaymentMethod{
    public void pay(double amount) {
        amount = amount + 25.0;
    }
}

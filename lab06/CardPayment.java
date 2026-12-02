public class CardPayment implements PaymentMethod{

    @Override

    public void pay(double amount) {
        amount = amount + 50.0;
    }
}

public class OrderService{
    double amount = 250.0;

    PaymentMethod paymentMethod;

    public void checkout(double amount){
        amount = amount - 50.0;
        System.out.println("Saldo wynosi: " + amount);
    }
}

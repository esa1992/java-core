package payment;

public class CardPayment implements PaymentMethod{
    @Override
    public void pay(long amount) {
        System.out.println("CARD: " + amount);
    }
}

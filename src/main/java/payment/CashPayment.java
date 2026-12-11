package payment;

public class CashPayment implements PaymentMethod{
    @Override
    public void pay(long amount) {
        System.out.println("Наличка: " + amount);
    }
}

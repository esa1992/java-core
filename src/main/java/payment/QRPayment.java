package payment;

public class QRPayment implements PaymentMethod {
    @Override
    public void pay(long amount) {
        System.out.println("QR: " + amount);
    }
}

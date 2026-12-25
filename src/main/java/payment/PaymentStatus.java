package payment;

public enum PaymentStatus {
    CREATED("Создан"),
    IN_PROGRESS("В обработке"),
    COMPLETED("Выполнен");

    private final String state;

    PaymentStatus(String state) {
        this.state = state;
    }

    public String getState () {
        return state;
    }
}
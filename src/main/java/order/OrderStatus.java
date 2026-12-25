package order;

public enum OrderStatus {
    NEW, PAID, SHIPPED, CANCELLED;

    public boolean canMoveTo (OrderStatus newState) {
        return switch (this) {
            case NEW -> newState == OrderStatus.PAID || newState == OrderStatus.CANCELLED;
            case PAID -> newState == OrderStatus.SHIPPED;
            case SHIPPED -> false;
            case CANCELLED -> false;
        };
    }
}

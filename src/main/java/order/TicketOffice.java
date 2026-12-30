package order;

public class TicketOffice {
    private int allSeat;
    private int seatBlocked;

    public TicketOffice(int allSeat) {
        this.allSeat = allSeat;
        this.seatBlocked = 0;
    }

    public int getAllSeat() {
        return allSeat;
    }

    public int getSeatBlocked () {
        return seatBlocked;
    }

    public void book (int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество не может быть <= 0");
        }

        if (count + seatBlocked > allSeat) {
            throw new NoSeatException("Нет доступных мест");
        }

        seatBlocked += count;

    }
}

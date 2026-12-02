package kitchen.model;

public class DaySales {
    private int billCount = 0;
    private int total = 0;

    // synchronized: only one counter can be inside at a time
    public synchronized int issueBill(int amount) {
        billCount++;
        total = total + amount;
        return billCount;
    }

    public synchronized int getBillCount() {
        return billCount;
    }

    public synchronized int getTotal() {
        return total;
    }
}



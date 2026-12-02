package kitchen.model;

public abstract class Counter implements Runnable {
    private String name;
    private String[] items;
    private DaySales sales;

    // this counter's own numbers (no synchronized needed)
    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    // subclasses fill this in
    public abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();   // step 1
                Thread.sleep(50);                               // step 2
                int billNo = sales.issueBill(price);            // step 3
                bills++;                                        // step 4
                amount = amount + price;
                System.out.println(String.format("B%02d", billNo)
                        + " " + name + " " + item + " Rs. " + price);   // step 5
            } catch (ItemUnavailableException e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            } catch (InterruptedException e) {
                System.out.println(name + " was interrupted");
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}

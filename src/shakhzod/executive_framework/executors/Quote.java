package shakhzod.executive_framework.executors;


public class Quote {
    private final String site;
    private final int price;

    // constructor
    public Quote(String site, int price) {
        this.site = site;
        this.price = price;
    }

    public String getSite() {
        return site;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Quote [site='%s', price=%d]", site, price);
    }
}

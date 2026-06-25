package after.second;

public class Customer {
    private boolean isLoyalCustomer;
    private boolean isFirstPurchase;
    private boolean hasCoupon;

    public Customer(boolean hasCoupon, boolean isFirstPurchase, boolean isLoyalCustomer) {
        this.hasCoupon = hasCoupon;
        this.isFirstPurchase = isFirstPurchase;
        this.isLoyalCustomer = isLoyalCustomer;
    }

    public boolean isLoyalCustomer() {
        return isLoyalCustomer;
    }

    public boolean isFirstPurchase() {
        return isFirstPurchase;
    }

    public boolean hasCoupon() {
        return hasCoupon;
    }
}

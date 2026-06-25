package after.second;

public class DiscountCalculator {
    //Задача: Упростите код, убрав вложенные условия, сделав его более читаемым и поддерживаемым.
    public double calculateDiscount(Customer customer) {
        double discount;
        boolean isLoyalCustomer = customer.isLoyalCustomer();

        if (isLoyalCustomer && customer.isFirstPurchase()) {
                discount = 0.10;
            } else if (isLoyalCustomer) {
                discount = 0.05;
            }
         else if (customer.hasCoupon()){
                discount = 0.07;
            } else {
                discount = 0.02;
            }
        return discount;
    }
}

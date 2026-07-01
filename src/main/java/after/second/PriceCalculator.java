package after.second;

public class PriceCalculator {
    DiscountCalculator calculator = new DiscountCalculator();
    public double calculatePrice(double price, Customer customer) {
       double discount = calculator.calculateDiscount(customer);
       return price * (1 - discount);
    }
}

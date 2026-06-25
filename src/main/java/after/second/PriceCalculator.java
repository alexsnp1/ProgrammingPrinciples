package after.second;

public class PriceCalculator {
    DiscountCalculator calculator = new DiscountCalculator();
    double discount;
    public double calculatePrice(double price, Customer customer) {
       discount = calculator.calculateDiscount(customer);
       return price * (1 - discount);
    }
}

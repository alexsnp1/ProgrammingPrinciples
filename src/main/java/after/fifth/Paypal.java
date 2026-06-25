package after.fifth;

public class Paypal implements PaymentType{
    @Override
    public void print(double amount) {
        System.out.println("Оплата через PayPal на сумму " + amount);
    }
}

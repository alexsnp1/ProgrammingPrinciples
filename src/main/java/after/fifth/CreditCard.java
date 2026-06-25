package after.fifth;

public class CreditCard implements PaymentType{
    @Override
    public void print(double amount) {
        System.out.println("Оплата кредитной картой на сумму " + amount);
    }
}

package after.fifth;

public class Bitcoin implements PaymentType{
    @Override
    public void print(double amount) {
        System.out.println("Оплата Bitcoin на сумму " + amount);
    }
}

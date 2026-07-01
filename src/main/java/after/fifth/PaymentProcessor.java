package after.fifth;

public class PaymentProcessor {
    //Задача: Избавьтесь от if-else, применив полиморфизм (наследование или интерфейсы).
    public void processPayment(PaymentType paymentType, double amount) {
        paymentType.print(amount);
        }
    }

package after.eighth;

public class EmailSender implements Sender{
    @Override
    public void send(String message) {
        System.out.println("Отправка email: " + message);
    }
}

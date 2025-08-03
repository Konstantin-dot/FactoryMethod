// Конкретный отправитель уведомлений по SMS.
public class SmsNotifier extends Notifier {
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}

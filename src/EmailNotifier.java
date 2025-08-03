// Конкретный отправитель уведомлений по email.
public class EmailNotifier extends Notifier {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

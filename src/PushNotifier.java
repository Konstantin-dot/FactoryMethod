// Конкретный отправитель push-уведомлений.
public class PushNotifier extends Notifier {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}

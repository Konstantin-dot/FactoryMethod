// Абстрактный класс Notifier определяет шаблон для отправки уведомлений, используя фабричный метод createNotification.
public abstract class Notifier {
    public abstract Notification createNotification();

    public void notifyUser(String message) {
        Notification notification = createNotification();
        notification.send(message);
    }
}

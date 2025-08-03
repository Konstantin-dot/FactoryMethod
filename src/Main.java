// Точка входа в программу. Выбирает тип уведомления по аргументу командной строки и отправляет сообщение пользователю.
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите тип уведомления: email | sms | push");
            return;
        }

        String type = args[0].toLowerCase();
        Notifier notifier;

        switch (type) {
            case "email":
                notifier = new EmailNotifier();
                break;
            case "sms":
                notifier = new SmsNotifier();
                break;
            case "push":
                notifier = new PushNotifier();
                break;
            default:
                System.out.println("Неизвестный тип уведомления: " + type);
                return;
        }

        notifier.notifyUser("Hello!");
    }
}

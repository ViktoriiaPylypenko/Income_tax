package app;

public class MessagePrinter implements Printer {

    //Реалізувати інтерфейс Printer. В класі, що реалізує цей інтерфейс, створити статичний внутрішній клас Message,
    // який є публічним і має всередині поля text, sender, конструктор для всіх параметрів, геттери та сеттери.
    public static class Message {
        private String text;
        private String sender;

        public Message(String text, String sender) {
            this.text = text;
            this.sender = sender;
        }

        public String getText() { return text; }
        public String getSender() { return sender; }

        public void setText(String text) { this.text = text; }
        public void setSender(String sender) { this.sender = sender; }
    }
    // Реалізація методу print
    @Override
    public void print(Message message) {

        if (message.getText() == null && message.getSender() == null) {

            Printer anonymousPrinter = new Printer() {
                @Override
                public void print(Message m) {
                    System.out.println(
                            "Опрацьовується пусте повідомлення від анонімного користувача..."
                    );
                }
            };

            anonymousPrinter.print(message);
            return;
        }

        if (message.getSender() == null || message.getSender().isEmpty()) {
            System.out.println(
                    "Анонімний користувач відправив повідомлення: "
                            + message.getText()
            );
        } else {
            System.out.println(
                    "Користувач " + message.getSender()
                            + " відправив повідомлення: "
                            + message.getText()
            );
        }
    }
}

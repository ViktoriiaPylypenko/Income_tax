package app;

public class Main {
    public static void main(String[] args) {

        MessagePrinter printer = new MessagePrinter();

        //Якщо поле sender в повідомленні пусте або null, то вивести текст:
        // "Анонімний користувач відправив повідомлення: <текст повідомлення тут>"

        MessagePrinter.Message msg1 =
                new MessagePrinter.Message("Hello!", null);

        //Якщо поле sender присутнє, виводити
        // "Користувач <sender> відправив повідомлення: <текст повідомлення тут>"

        MessagePrinter.Message msg2 =
                new MessagePrinter.Message("How are you?", "Vikki");

        //Якщо обидва поля text та sender пусті (null), створити анонімний клас,
        // що буде обробляти таке пусте повідомлення і друкувати в консоль:
        // "Опрацьовується пусте повідомлення від анонімного користувача..."

        MessagePrinter.Message msg3 =
                new MessagePrinter.Message(null, null);

        printer.print(msg1);
        printer.print(msg2);
        printer.print(msg3);
    }
}
package lesson10.task3;

/** Базовый контакт: имя и абстрактные операции отправки сообщения и печати. */
public abstract class Contact {
    private final String name;

    public Contact(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void sendMessage();

    public abstract void print();
}

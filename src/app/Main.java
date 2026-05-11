package app;

//Створіть клас Person.Оголосіть поля для цих характеристик
class Person {
    String name;
    int age;
    String profession;

    // Cтворіть конструктор класу,
    // який дозволяє встановити значення цих полів при створенні об'єкта класу Person.
    public Person(String name, int age, String profession) {
        this.name = name;
        this.age = age;
        this.profession = profession;
    }


    // Додайте метод в клас Person, який дозволяє встановити нову професію для особи
    public void setProfession(String newProfession) {
        this.profession = newProfession;
    }

    // Метод виводу оновленної інформації про цю особу на екран
    public void printInfo() {
        System.out.println("Ім'я: " + name + ", Вік: " + age + ", Професія: " + profession);
    }
}

public class Main {
    public static void main(String[] args) {

        // Створіть об'єкти класу Person для трьох різних осіб, використовуючи конструктор класу Person
        Person p1 = new Person("John", 30, "Інженер");
        Person p2 = new Person("Mary", 25, "Вчитель");
        Person p3 = new Person("Bob", 35, "Лікар");

        // Виведіть інформацію про цих осіб на екран.
        p1.printInfo();
        p2.printInfo();
        p3.printInfo();

        System.out.println();

        // Об'єкт для зміни професії
        Person p4 = new Person("Alice", 28, "Архітектор");

        p4.printInfo();
        System.out.println("(Після оновлення професії)");

        // Зміна професії
        p4.setProfession("Дизайнер");

        p4.printInfo();
    }
}
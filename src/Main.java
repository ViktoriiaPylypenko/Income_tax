public class Main {
    public static void main(String[] args) {

        Employee emp = new Employee(
                "Viktoria Pylypenko",
                "Java Developer",
                "viki@gmail.com",
                "+380639857612",
                28
        );

        System.out.println("Ім'я: " + emp.getName());
        System.out.println("Посада: " + emp.getPosition());
        System.out.println("Email: " + emp.getEmail());
        System.out.println("Телефон: " + emp.getPhone());
        System.out.println("Вік: " + emp.getAge());
        System.out.println(" ");

        Car car = new Car();
        car.start();
    }
}
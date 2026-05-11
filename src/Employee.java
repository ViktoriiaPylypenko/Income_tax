public class Employee {

    private final String name;
    private final String position;
    private final String email;
    private final String phone;
    private final int age;

    // Конструктор з валідацією
    public Employee(String name, String position, String email, String phone, int age) {
        this.name = name;
        this.position = position;
        this.email = email;
        this.phone = phone;
        this.age = Math.max(age, 0);

        //if (age > 0) {
        //    this.age = age;
       // } else {
       //     this.age = 0;
       // }
    }

    // Геттери
    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Employee {" +
                "\n  ПІБ: " + name +
                "\n  Посада: " + position +
                "\n  Email: " + email +
                "\n  Телефон: " + phone +
                "\n  Вік: " + age +
                "\n}";
    }
}
public class DayAdvisor implements Advisor {

    @Override
    public void advise(Day day) {
        switch (day) {

            // Будні дні (понеділок - четвер)
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
                System.out.println("Будній день: сфокусуйся на задачах і плануй cвій робочий день для кращої " +
                        "продуктивності!");
                break;

            // П’ятниця
            case FRIDAY:
                System.out.println("Happy Friday!");
                break;

            // Вихідні
            case SATURDAY:
            case SUNDAY:
                System.out.println("Вихідні! Рекомендуємо відвідати парк, кіно або зустрітися з друзями.");
                break;
        }
    }
}
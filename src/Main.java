public class Main {
    public static void main(String[] args) {
        System.out.println("Task1");
        String firstName = "Ivan"; // Имя
        String middleName = "Ivanovich"; // Отчество
        String lastName = "Ivanov"; // Фамилия
        String fullName = lastName;
        fullName += " " + firstName;
        fullName += " " + middleName; //  Ф.И.О.
        System.out.println("Ф.И.О. сотрудника - " + fullName);


        System.out.println("Task2");
        System.out.println("Ф.И.О. сотрудника для заполнения отчетов - " + fullName.toUpperCase());


        System.out.println("Task3");
        String fullName3 = "Иванов Семён Семёнович";
        String fullname3_1 = fullName3.replace('ё', 'е');
        System.out.println("Данные Ф.И.О. сотрудника - " + fullname3_1);
    }
}
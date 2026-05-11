import java.time.LocalDate;

public class Main {

    //        Задача 1 (метод)
    public static String determineLeapYear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            return year + " год является високосным";
        } else {
            return year + " год не является високосным";
        }
    }

    //        Задача 2 (метод)
    public static String identifyMessage(int system, int year) {
        int currentYear = LocalDate.now().getYear();
        if (system == 0 && year < currentYear) {
            return "Установите облегченную версию приложения для iOS по ссылке";
        } else if (system == 0 && year == currentYear) {
            return "Установите версию приложения для iOS по ссылке";
        } else if (system == 1 && year < currentYear) {
            return "Установите облегченную версию приложения для Android по ссылке";
        } else if (system == 1 && year == currentYear) {
            return "Установите версию приложения для Android по ссылке";
        }
        return "Error";
    }

    //        Задача 3 (метод)
    public static int calculateDeliveryTime(int distance) {
        int days = 0;
        if (distance >= 0 && distance <= 20) {
            days = 1;
        } else if (distance > 20 && distance <= 60) {
            days = 2;
        } else if (distance > 60 && distance <= 100) {
            days = 3;
        }
        return days;
    }

    public static void main(String[] args) {

//        Задача 1
        int isLeapYear = 2021;
        System.out.println(determineLeapYear(isLeapYear) + "\n");

//        Задача 2
        int operationSystem = 0;
        int clientDeviceYear = 2015;
        System.out.println(identifyMessage(operationSystem, clientDeviceYear) + "\n");

//        Задача 3
        int deliveryDistance = 95;
        if (calculateDeliveryTime(deliveryDistance) > 0) {
            System.out.println("Потребуется дней: " + calculateDeliveryTime(deliveryDistance));
        } else {
            System.out.println("На ваш адрес доставка не предусмотрена");
        }
    }
}
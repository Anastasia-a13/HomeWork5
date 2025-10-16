public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        int clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для IOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Приложение недоступно для данной Операционной системы");
        }
        System.out.println("Задача №2");
        int clientOS2 = 1;
        int clientDeviseYear = 2014;
        if (clientOS2 == 0 && clientDeviseYear < 2015) {
            System.out.println("Установите облегченную версию приложения для IOS по ссылке");
        } else if (clientOS2 == 1 && clientDeviseYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS2 == 0) {
            System.out.println("Установите версию приложения для IOS по ссылке");
        } else if (clientOS2 == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Приложение недоступно для данной Операционной системы");
        }
        System.out.println("Задача №3");
        int year = 1989;
        if (year > 1584) {
            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                System.out.println(year + " год является високосным");
            } else {
                System.out.println(year + " год не является високосным");
            }
        } else {
            System.out.println("Год должен быть больше, чем 1584, в котором был введен високосный год");
        }
        System.out.println("Задача №4");
        int deliveryDistance = 95;
        int deliveryDays;
        if (deliveryDistance < 20) {
            deliveryDays = 1;
        } else if (deliveryDistance < 60) {
            deliveryDays = 2;
        } else if (deliveryDistance < 100) {
            deliveryDays = 3;
        } else {
            deliveryDays = 0;
        }
        if (deliveryDays > 0) {
            System.out.println("Для доставки карты потребуется дней: " + deliveryDays);
        } else {
            System.out.println("Адрес вне зоны доставки, приносим свои извинения");
        }
//Другой вариант записи задачи - какой грамотнее применить, 1 или 2?
        System.out.println("Задача №4");
        int deliveryDistance2 = 57;
        int deliveryDays2;
        if (deliveryDistance2 < 20) {
            deliveryDays2 = 1;
            System.out.println("Для доставки карты потребуется дней: " + deliveryDays2);
        } else if (deliveryDistance2 < 60) {
            deliveryDays2 = 2;
            System.out.println("Для доставки карты потребуется дней: " + deliveryDays2);
        } else if (deliveryDistance2 < 100) {
            deliveryDays2 = 3;
            System.out.println("Для доставки карты потребуется дней: " + deliveryDays2);
        } else {
            System.out.println("Адрес вне зоны доставки, приносим свои извинения");
        }
        System.out.println("Задача №5");
        int monthNumber = 7;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println("Зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Лето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Осень");
                break;
            default:
                System.out.println("Такого времени года не существует");
        }
    }
}
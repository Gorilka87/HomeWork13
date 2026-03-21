import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Mentor");
        System.out.println();
        System.out.println("Задания№1");
        checkLeapYear(2024);
        System.out.println();
        System.out.println("Задача №2");
        recommendApp(0, 2014);
        System.out.println();
        System.out.println("Задача№3");
        int deliveryDistance = 30;
        int daysNeeded = calculateDeliveryDays(deliveryDistance);
        System.out.println("Потребуется дней: " + daysNeeded);
        System.out.println();
        System.out.println("Finished! Thanks!");
    }
        public static void recommendApp ( int clientOS, int clientDeviceYear) {
            int currentYear = LocalDate.now().getYear();
            boolean isOldDevice = clientDeviceYear < currentYear;
            if (clientOS == 0) {
                if (isOldDevice) {
                    System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                } else {
                    System.out.println("Установите версию приложения для iOS по ссылке");
                }
            } else if (clientOS == 1) { // Android
                if (isOldDevice) {
                    System.out.println("Установите облегченную версию приложения для Android по ссылке");
                } else {
                    System.out.println("Установите версию приложения для Android по ссылке");
                }
            } else {
                System.out.println("Неизвестная операционная система");
            }
        }
        public static void checkLeapYear ( int year){
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                    System.out.println(year + " год — високосный год");
                } else {
                    System.out.println(year + " год — невисокосный год");
                }
        }
    public static int calculateDeliveryDays(int distance) {
        if (distance <= 20) {
            return 1;
        } else if (distance <= 60) {
            return 2;
        } else if (distance <= 100) {
            return 3;
        } else {
            return 0;
        }
    }

}


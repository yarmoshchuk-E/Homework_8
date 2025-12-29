public class Main {
    public static void main(String[] args) {
        System.out.println("Task_1");
        for (byte a = 1; a <= 10; a++) {
            System.out.println(a);
        }
        System.out.println("Task_2");
        for (byte b = 10; b >= 1; b--) {
            System.out.println(b);
        }
        System.out.println("Task_3");
        for (byte c = 0; c <= 17; c += 2) {
            System.out.println(c);
        }
        System.out.println("Task_4");
        for (byte d = 10; d >= -10; d--) {
            System.out.println(d);
        }
        System.out.println("Task_5");
        for (short year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " год является високосным;");
        }
        System.out.println("Task_6");
        for (byte additionSequence = 7; additionSequence <= 98; additionSequence += 7) {
            System.out.println(additionSequence);
        }
        System.out.println("Task_7");
        for (short multiplicationSequence = 1; multiplicationSequence <= 512; multiplicationSequence *= 2) {
            System.out.println(multiplicationSequence);
        }
        System.out.println("Task_8");
        int total = 0;
        int piggyBank = 29000;
        for (int mounth = 1; mounth <= 12; mounth++) {
            total = total + piggyBank;
            System.out.println("Месяц " + mounth + ", сумма накоплений равна " + total + " рублей.");
        }
        System.out.println("Task_9");
        int totalBank = 0;
        for (int mounth = 1; mounth <= 12; ++mounth) {
            totalBank = totalBank + (totalBank / 100);
            totalBank = totalBank + piggyBank;
            System.out.println("Месяц " + mounth + ", сумма накоплений равна " + totalBank + "рублей.");
        }
        System.out.println("Task_10");
        System.out.println("Таблица умножения на 2:");
        for (int t = 1; t <= 10; t++) {
            System.out.println("2*" + t + "=" + (2 * t));
        }
    }
}
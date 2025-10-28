import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int earnings = 0;    // доходы
        int spendings = 0;   // расходы

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");

            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            } else {
                int operation = Integer.parseInt(input);
                switch (operation) {
                    case 1:
                        System.out.println("Введите сумму дохода:");
                        String moneyStr = scanner.nextLine();
                        int money = Integer.parseInt(moneyStr);
                        earnings += money;
                        break;
                    case 2:
                        System.out.println("Введите сумму расхода:");
                        String spendStr = scanner.nextLine();
                        int spends = Integer.parseInt(spendStr);
                        spendings += spends;
                        break;
                    case 3:
                        if (taxEarningsMinusSpendings(earnings, spendings) < taxEarningsPercent(earnings)) {
                            System.out.println("Мы советуем Вам УСН доходы минус расходы");
                            System.out.println("Ваш налог составит: " + taxEarningsMinusSpendings(earnings, spendings) + " рублей");
                            System.out.println("Налог на другой системе: " + taxEarningsPercent(earnings) + " рублей");
                            System.out.println("Экономия: " + (taxEarningsPercent(earnings) - taxEarningsMinusSpendings(earnings, spendings)) + " рублей");
                        } else if (taxEarningsMinusSpendings(earnings, spendings) > taxEarningsPercent(earnings)) {
                            System.out.println("Мы советуем Вам УСН доходы");
                            System.out.println("Ваш налог составит: " + taxEarningsPercent(earnings) + " рублей");
                            System.out.println("Налог на другой системе: " + (taxEarningsMinusSpendings(earnings, spendings) + " рублей"));
                            System.out.println("Экономия: " + (taxEarningsMinusSpendings(earnings, spendings) - taxEarningsPercent(earnings)) + " рублей");
                        } else {
                            System.out.println("Можете выбрать любую систему налогообложения");
                        }
                        System.out.println();
                        break;
                    default:
                        System.out.println("Такой операции нет");
                }

            }

        }
        System.out.println("Программа завершена!");
    }


    public static int taxEarningsPercent(int earnings) {
        return earnings * 6 / 100;
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }
}

import java.util.Scanner;

public class FinancialCalculatorException {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            calculate();
        } catch (LimitException e) {
            System.out.println(e.getMessage() + ": " + e.getAttempts());
        }
    }

    public static double getInterest(final double rate, final int time, final double principal) {
        final double multiplier = Math.pow(1.0 + rate/100.0, time) - 1.0;
        return multiplier * principal;
    }

    public static int getIntLimited(String greeting, int attempts) {
        for (int counter = 0; counter < attempts; counter++) {
            System.out.println(greeting + " => ");
            try {
                int value;
                try {
                    value = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    throw new InputException("Введено не число");
                }
                if (value < 0) {
                    throw new InputException("Введено отрицательное значение");
                }
                return value;
            } catch (InputException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
            }
        }
        throw new LimitException("Превышен лимит ошибок ввода", attempts);
    }

    public static double getDoubleLimited(String greeting, int attempts) {
        for (int counter = 0; counter < attempts; counter++) {
            System.out.println(greeting + " => ");
            try {
                double value;
                try {
                    value = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    throw new InputException("Введено не число");
                }
                if (!Double.isFinite(value)) {
                    throw new InputException("Введено не число");
                }
                if (value < 0) {
                    throw new InputException("Введено отрицательное значение");
                }
                return value;
            } catch (InputException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
            }
        }
        throw new LimitException("Превышен лимит ошибок ввода", attempts);
    }

    public static void calculate() {
        final double rate = getDoubleLimited("Введите ставку", 3);
        final double principal = getDoubleLimited("Введите размер вклада", 3);
        final int time = getIntLimited("Введите срок вклада в месяцах", 5);
        System.out.println("Ваша выгода = " + getInterest(rate, time, principal));
    }
}

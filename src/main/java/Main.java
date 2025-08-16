import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int a  = Integer.parseInt(scanner.nextLine());

        System.out.print("Введите второе число: ");
        int b = Integer.parseInt(scanner.nextLine());

        Task1 calculator = new Task1();
        calculator.compareTwoNumbers(a, b);
        calculator.addTwoNumbers(a, b);
        calculator.multiplyTwoNumbers(a, b);
        calculator.subtractTwoNumbers(a, b);
        calculator.divideTwoNumbers(a, b);

        System.out.print("Введите первую строку: ");
        String string1 = scanner.nextLine();

        System.out.print("Введите вторую строку: ");
        String string2 = scanner.nextLine();

        Task2.compareString(string1, string2);
        Task3.showEvenNumbers(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    }
}
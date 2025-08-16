public class Task1 {

    public int a;
    public int b;

    public void compareTwoNumbers(int a, int b) {
        if (a > b) {
            System.out.println("Первое число больше второго " + "a > b");
        } else if (a < b) {
            System.out.println("Второе число больше первого " + "a < b");
        } else {
            System.out.println("Числа равны " + "a = b");
        }
    }

    public void addTwoNumbers(int a, int b) {
        System.out.println("Результат сложения " + (a + b));
    }

    public void multiplyTwoNumbers(int a, int b) {
        System.out.println("Результат умножения " + (a * b));
    }

    public void subtractTwoNumbers(int a, int b) {
        System.out.println("Результат вычитания " + (a - b));
    }

    public void divideTwoNumbers(int a, int b) {
        System.out.println("Результат деления " + ((float)a / b));
    }
}
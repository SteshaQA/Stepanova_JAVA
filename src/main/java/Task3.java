public class Task3 {
    public static void showEvenNumbers(int[] numbers) {
        for (int i : numbers) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}

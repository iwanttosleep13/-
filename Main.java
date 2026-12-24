import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static final int COUNT = 1000;

    public static void main(String[] args) {
        String file = args.length > 0 ? args[0] : "numbers.txt";
        int[] numbers = new int[COUNT];
        int min37 = Integer.MAX_VALUE;
        int max73 = Integer.MIN_VALUE;
        try (Scanner sc = new Scanner(new File(file))) {
            // первый проход: ищем границы
            for (int i = 0; i < COUNT; i++) {
                if (!sc.hasNextInt()) {
                    System.out.println("не хватает чисел");
                    return;
                }
                int x = sc.nextInt();
                numbers[i] = x;
                if (x % 37 == 0) min37 = Math.min(min37, x);
                if (x % 73 == 0) max73 = Math.max(max73, x);
            }
        } catch (FileNotFoundException e) {
            System.out.println("файл не найден");
            return;
        }

        if (min37 == Integer.MAX_VALUE || max73 == Integer.MIN_VALUE) {
            System.out.println("границы не найдены");
            return;
        }
        int low = Math.min(min37, max73);
        int high = Math.max(min37, max73);
        int pairs = 0;
        long minSum = Long.MAX_VALUE;
        // второй проход: проверяем соседние пары
        for (int i = 0; i < COUNT - 1; i++) {
            boolean first = numbers[i] > low && numbers[i] < high;
            boolean second = numbers[i + 1] > low && numbers[i + 1] < high;
            if (first != second) {
                pairs++;
                minSum = Math.min(minSum, (long) numbers[i] + numbers[i + 1]);
            }
        }
        System.out.println("количество пар: " + pairs);
        System.out.println("минимальная сумма: " + (pairs == 0 ? -1 : minSum));
    }
}

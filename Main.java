import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String file = args.length == 0 ? "numbers.txt" : args[0];
        ArrayList<Integer> numbers = new ArrayList<>();
        int min37 = Integer.MAX_VALUE;
        int max73 = Integer.MIN_VALUE;

        // первый проход - читаем все числа и ищем границы
        try (Scanner sc = new Scanner(new File(file))) {
            while (sc.hasNextInt()) {
                int x = sc.nextInt();
                numbers.add(x);
                if (x % 37 == 0 && x < min37) min37 = x;
                if (x % 73 == 0 && x > max73) max73 = x;
            }
            if (sc.hasNext()) {
                System.out.println("в файле есть нечисловые данные");
                return;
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
        int count = 0;
        long minSum = Long.MAX_VALUE;

        // второй проход - проверяем соседние числа
        for (int i = 0; i < numbers.size() - 1; i++) {
            int a = numbers.get(i);
            int b = numbers.get(i + 1);
            boolean first = a > low && a < high;
            boolean second = b > low && b < high;
            if (first != second) {
                count++;
                long sum = (long) a + b;
                if (sum < minSum) minSum = sum;
            }
        }
        if (count == 0) minSum = -1;
        System.out.println("количество пар: " + count);
        System.out.println("минимальная сумма: " + minSum);
    }
}

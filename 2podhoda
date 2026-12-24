import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String file = "numbers.txt";
        if (args.length > 0) file = args[0];
        Scanner sc = new Scanner(new File(file));
        int[] a = new int[1000];
        int min37 = Integer.MAX_VALUE;
        int max73 = Integer.MIN_VALUE;

        // первый проход - ищем границы
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
            if (a[i] % 37 == 0 && a[i] < min37) min37 = a[i];
            if (a[i] % 73 == 0 && a[i] > max73) max73 = a[i];
        }
        sc.close();
        if (min37 == Integer.MAX_VALUE || max73 == Integer.MIN_VALUE) {
            System.out.println("границы не найдены");
            return;
        }

        int low = Math.min(min37, max73);
        int high = Math.max(min37, max73);
        int count = 0;
        long minSum = Long.MAX_VALUE;
        // второй проход - ищем пары
        for (int i = 0; i < a.length - 1; i++) {
            boolean first = a[i] > low && a[i] < high;
            boolean second = a[i + 1] > low && a[i + 1] < high;
            if (first != second) {
                count++;
                long sum = (long) a[i] + a[i + 1];
                if (sum < minSum) minSum = sum;
            }
        }
        if (count == 0) minSum = -1;
        System.out.println("количество пар: " + count);
        System.out.println("минимальная сумма: " + minSum);
    }
}

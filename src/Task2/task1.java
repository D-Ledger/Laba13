package Task2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] array = null;

        try {
            System.out.print("Введите размер массива: ");
            int size = in.nextInt();
            array = new int[size];

            System.out.println("Введите элементы массива (целые числа):");
            for (int i = 0; i < size; i++) {
                array[i] = in.nextInt();
            }

            int sum = 0;
            int count = 0;
            for (int num : array) {
                if (num > 0) {
                    sum += num;
                    count++;
                }
            }
            double average = (double) sum / count;
            if (count == 0) {
                throw new ArithmeticException("Положительные элементы отсутствуют");
            }
            System.out.println("Среднее значение положительных элементов: " + average);

        } catch (InputMismatchException e) {
            System.err.println("Ведена строка вместо числа или несоответствие типу данных int");
        } catch (ArithmeticException e) {
            System.err.println(e.getMessage() + " деление на ноль невозможно");
        }
    }
}

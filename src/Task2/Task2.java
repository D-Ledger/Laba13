package Task2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] matrix = {
                {2, 5, 13, 65},
                {3, 8, 10, 44},
                {12, 9, 55, 33}
        };

        try {
            System.out.print("Введите номер столбца для вывода (индексация с 0): ");
            int colIndex = in.nextInt();

            System.out.println("Элементы столбца " + colIndex + ":");
            for (int i = 0; i < matrix.length; i++) {
                System.out.println(matrix[i][colIndex]);
            }
        } catch (InputMismatchException e) {
            System.err.println("Введена строка вместо числового индекса");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Столбец с таким номером не существует в матрице");
        }
    }
}

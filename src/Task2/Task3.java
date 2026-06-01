package Task2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        try {
            System.out.print("Введите количество элементов массива: ");
            int size = in.nextInt();
            byte[] array = new byte[size];

            System.out.println("Введите элементы типа byte (от -128 до 127):");
            for (int i = 0; i < size; i++) {
                array[i] = in.nextByte();
            }

            int currentSum = 0;
            for (byte b : array) {
                currentSum += b;
                if (currentSum < Byte.MIN_VALUE || currentSum > Byte.MAX_VALUE) {
                    throw new ArithmeticException("Вычисление значения вышло за границы диапазона типа byte");
                }
            }

            byte finalSum = (byte) currentSum;
            System.out.println("Сумма элементов массива: " + finalSum);

        } catch (InputMismatchException e) {
            System.err.println("Введена строка или число вне допустимого диапазона byte (-128 ... 127)");
        } catch (ArithmeticException e) {
            System.err.println(e.getMessage());
        }
    }
}

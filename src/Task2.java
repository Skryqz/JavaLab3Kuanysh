import java.util.Arrays;
import java.util.Random;

public class Task2 {
    // Пузырьковая сортировка по возрастанию
    static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break; // массив уже отсортирован
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        int[] arr = new int[15];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100) + 1; // от 1 до 100
        }

        System.out.println("Исходный массив:        " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("Отсортированный массив: " + Arrays.toString(arr));
    }
}

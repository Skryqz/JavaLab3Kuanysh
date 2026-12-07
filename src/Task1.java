import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String str = sc.nextLine();
        System.out.print("Введите позицию k: ");
        int k = sc.nextInt();
        System.out.println();
        System.out.println("Строка: \"" + str + "\", длина: " + str.length() + ", k = " + k);

        // Позиция k считается с 1 (первый символ строки имеет позицию 1)
        if (k < 1 || k > str.length()) {
            System.out.println("Ошибка: позиция " + k + " вне строки (допустимо от 1 до " + str.length() + ")");
        } else {
            char ch = str.charAt(k - 1);
            System.out.println("Символ на позиции " + k + ": '" + ch + "'");
        }
        sc.close();
    }
}

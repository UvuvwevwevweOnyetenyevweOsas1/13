import java.io.*;
import java.util.Scanner;

public class TextEditor {

    static Scanner scanner = new Scanner(System.in);
    static String fileName = "text.txt";

    public static void main(String[] args) {

        while (true) {

            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                writeToFile();
            }
            else if (choice == 2) {
                readFile();
            }
            else if (choice == 3) {
                readRange();
            }
            else if (choice == 4) {
                insertLine();
            }
            else if (choice == 5) {
                System.out.println("Вихід...");
                break;
            }
            else {
                System.out.println("Невірний вибір");
            }
        }
    }

    public static void showMenu() {

        System.out.println("\n--- Текстовий редактор ---");
        System.out.println("1 - Записати рядки у файл");
        System.out.println("2 - Прочитати файл");
        System.out.println("3 - Прочитати діапазон рядків");
        System.out.println("4 - Вставити рядок у позицію");
        System.out.println("5 - Вийти");
        System.out.print("Ваш вибір: ");
    }

    public static void writeToFile() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName, true))) {

            int lineNumber = countLines() + 1;

            System.out.println("Вводьте рядки (exit - завершити):");

            while (true) {

                System.out.print(lineNumber + ": ");
                String text = scanner.nextLine();

                if (text.equals("exit")) {
                    break;
                }

                writer.write(text);
                writer.newLine();

                lineNumber++;
            }

        } catch (IOException e) {
            System.out.println("Помилка запису");
        }
    }

    public static void readFile() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;
            int number = 1;

            while ((line = reader.readLine()) != null) {

                System.out.println(number + ": " + line);
                number++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання");
        }
    }

    public static void readRange() {

        System.out.print("Початковий рядок: ");
        int start = scanner.nextInt();

        System.out.print("Кінцевий рядок: ");
        int end = scanner.nextInt();
        scanner.nextLine();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;
            int number = 1;

            while ((line = reader.readLine()) != null) {

                if (number >= start && number <= end) {
                    System.out.println(number + ": " + line);
                }

                number++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання");
        }
    }

    public static void insertLine() {

        System.out.print("У який рядок вставити: ");
        int position = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введіть текст: ");
        String newLine = scanner.nextLine();

        String[] lines = new String[1000];
        int count = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                lines[count] = line;
                count++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання");
        }

        for (int i = count; i >= position; i--) {
            lines[i] = lines[i - 1];
        }

        lines[position - 1] = newLine;
        count++;

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (int i = 0; i < count; i++) {

                writer.write(lines[i]);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Помилка запису");
        }
    }

    public static int countLines() {

        int count = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            while (reader.readLine() != null) {
                count++;
            }

        } catch (IOException e) {
            return 0;
        }

        return count;
    }
}
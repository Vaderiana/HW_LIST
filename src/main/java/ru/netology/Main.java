package ru.netology;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        List<String> todos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();

            System.out.print("Ваш выбор: ");
            String input = scanner.nextLine();
            int operation = Integer.parseInt(input);

            switch (operation) {
                case 0:
                    System.out.println("Выход из программы.");
                    return;

                case 1:
                    System.out.print("Введите название задачи: ");
                    String task = scanner.nextLine();

                    if (todos.contains(task)) {
                        System.out.println("Такое дело уже существует!");
                    } else {
                        todos.add(task);
                        System.out.println("Добавлено!");
                    }

                    printTodos(todos);
                    break;

                case 2:
                    printTodos(todos);
                    break;

                case 3:
                    System.out.print("Введите номер для удаления: ");
                    int number = Integer.parseInt(scanner.nextLine());

                    if (number < 1 || number > todos.size()) {
                        System.out.println("Дела с таким номером нет.");
                    } else {
                        todos.remove(number - 1);
                        System.out.println("Удалено!");
                    }

                    printTodos(todos);
                    break;

                case 4:
                    System.out.print("Введите задачу для удаления: ");
                    String taskToRemove = scanner.nextLine();

                    if (todos.contains(taskToRemove)) {
                        todos.remove(taskToRemove);
                        System.out.println("Удалено!");
                    } else {
                        System.out.println("Дела с таким названием нет.");
                    }

                    printTodos(todos);
                    break;

                default:
                    System.out.println("Такой операции нет.");
                    printTodos(todos);
            }
        }
    }

    public static void printMenu() {
        System.out.println();
        System.out.println("Выберите операцию:");
        System.out.println("0. Выход из программы");
        System.out.println("1. Добавить дело");
        System.out.println("2. Показать дела");
        System.out.println("3. Удалить дело по номеру");
        System.out.println("4. Удалить дело по названию");
    }

    public static void printTodos(List<String> todos) {
        System.out.println("Ваш список дел:");

        if (todos.isEmpty()) {
            System.out.println("Список дел пуст.");
            return;
        }

        for (int i = 0; i < todos.size(); i++) {
            System.out.println((i + 1) + ". " + todos.get(i));
        }
    }
}
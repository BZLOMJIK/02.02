package lesson19.task1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

/** Урок 19. Задание 1. Файловый менеджер. */
public class Practicum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String command = scanner.nextLine();

            if ("exit".equals(command)) {
                System.out.println("Выход.");
                System.exit(0);
            }

            System.out.println("Введите путь к файлу/директории: ");
            String enteredPath = scanner.nextLine();
            Path path = Paths.get(enteredPath);

            // для mkdir и touch путь как раз ещё не должен существовать,
            // поэтому проверку делаем только для команд, работающих с готовым объектом
            boolean needsExistingPath = "ls".equals(command)
                    || "rename".equals(command)
                    || "rm_file".equals(command);
            if (needsExistingPath && !Files.exists(path)) {
                System.out.println("Введённый путь не существует.");
                break;
            }

            switch (command) {
                case "ls":
                    try {
                        for (String element : path.toFile().list()) {
                            System.out.println(element);
                        }
                    } catch (Exception e) {
                        System.out.println("Произошла ошибка при запросе содержимого директории.");
                        e.printStackTrace();
                    }
                    break;

                case "mkdir":
                    try {
                        Files.createDirectory(path);
                        System.out.println("Директория создана.");
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при создании директории.");
                        e.printStackTrace();
                    }
                    break;
                case "touch":
                    try {
                        Files.createFile(path);
                        System.out.println("Файл создан.");
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при создании файла.");
                        e.printStackTrace();
                    }
                    break;
                case "rename":
                    System.out.println("Введите новое имя файла/директории: ");
                    String newName = scanner.nextLine();

                    try {
                        Files.move(path, path.resolveSibling(newName),
                                StandardCopyOption.REPLACE_EXISTING);
                        System.out.println("Переименование выполнено.");
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при переименовании файла/директории.");
                        e.printStackTrace();
                    }
                    break;
                case "rm_file":
                    try {
                        if (!Files.isDirectory(path)) {
                            Files.deleteIfExists(path);
                            System.out.println("Файл удалён.");
                        } else {
                            System.out.println("С помощью этой команды можно удалить только файл!");
                        }
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при удалении файла.");
                        e.printStackTrace();
                    }
                    break;
                default:
                    System.out.println("Извините, такой команды пока нет.");
            }
        }
    }

    public static void printMenu() {
        System.out.println("Что вы хотите сделать? ");
        System.out.println("ls - посмотреть содержимое директории.");
        System.out.println("mkdir - создать директорию.");
        System.out.println("touch - создать файл.");
        System.out.println("rename - переименовать директорию/файл.");
        System.out.println("rm_file - удалить файл.");
        System.out.println("exit - выход.");
    }
}

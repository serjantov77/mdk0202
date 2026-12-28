import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Practicum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String command = scanner.nextLine();

            if ("exit".equals(command)) {
                System.out.println("Выход.");
                return;
            }

            System.out.println("Введите путь к файлу/директории: ");
            String enteredPath = scanner.nextLine();
            try {
                Path path = Paths.get(enteredPath);
                if (!command.equals("touch") && !command.equals("mkdir") && !Files.exists(path)) {
                    System.out.println("Введённый путь не существует.");
                    continue;
                }

                switch (command) {
                    case "ls":
                        String[] elements = path.toFile().list();
                        if (elements == null) {
                            System.out.println("Не удалось прочитать директорию.");
                            break;
                        }
                        for (String element : elements) {
                            System.out.println(element);
                        }
                        break;
                    case "mkdir":
                        Files.createDirectory(path);
                        break;
                    case "touch":
                        Files.createFile(path);
                        break;
                    case "rename":
                        System.out.println("Введите новое имя файла/директории: ");
                        String newName = scanner.nextLine();
                        Files.move(path, path.resolveSibling(newName), StandardCopyOption.REPLACE_EXISTING);
                        break;
                    case "move":
                        System.out.println("Введите путь к целевой директории: ");
                        Path target = Paths.get(scanner.nextLine());
                        Files.move(path, target.resolve(path.getFileName()));
                        break;
                    case "rm_file":
                        if (Files.isDirectory(path)) {
                            System.out.println("С помощью этой команды можно удалить только файл!");
                        } else {
                            Files.deleteIfExists(path);
                        }
                        break;
                    case "rm_dir":
                        if (Files.isDirectory(path)) {
                            Files.deleteIfExists(path);
                        } else {
                            System.out.println("Укажите директорию.");
                        }
                        break;
                    default:
                        System.out.println("Извините, такой команды пока нет.");
                }
            } catch (IOException | java.nio.file.InvalidPathException e) {
                System.out.println("Ошибка: " + e.getMessage());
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
        System.out.println("move - переместить файл или директорию.");
        System.out.println("rm_dir - удалить пустую директорию.");
        System.out.println("exit - выход.");
    }
}

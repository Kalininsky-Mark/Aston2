package org.example.userservice;

import org.example.userservice.customException.UserNotFoundException;
import org.example.userservice.dto.CreateUserRequest;
import org.example.userservice.dto.UpdateUserRequest;
import org.example.userservice.dto.UserResponse;
import org.example.userservice.kafka.UserEventPublisher;
import org.example.userservice.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import java.util.List;
import java.util.Scanner;


@SpringBootApplication
@EnableDiscoveryClient
public class Main implements CommandLineRunner {

    private final UserService userService;
    private final ConfigurableApplicationContext context;
    private final UserEventPublisher publisher;

    public Main(UserService userService, ConfigurableApplicationContext context, UserEventPublisher publisher) {
        this.userService = userService;
        this.context = context;
        this.publisher = publisher;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }


    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean end = false;

        try {
            while (!end) {
                printMenu();
                int command = readInt(scanner, "Введите команду: ");

                switch (command) {
                    case 1 -> addUser(scanner);
                    case 2 -> deleteUser(scanner);
                    case 3 -> updateUser(scanner);
                    case 4 -> findByName(scanner);
                    case 5 -> listAll();
                    case 6 -> clearAll();
                    case 0 -> end = true;
                    default -> System.out.println("Неизвестная команда: " + command);
                }
            }
        } finally {
            scanner.close();
        }

        SpringApplication.exit(context, () -> 0);
    }


    private void printMenu() {
        System.out.println();
        System.out.println("1. добавить пользователя");
        System.out.println("2. удалить пользователя");
        System.out.println("3. заменить данные пользователя");
        System.out.println("4. найти пользователя по имени");
        System.out.println("5. вывести список всех пользователей");
        System.out.println("6. очистить список пользователей");
        System.out.println("0. выход");
    }

    private int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Введите число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private void addUser(Scanner scanner) {
        System.out.print("Введите имя: ");
        String name = scanner.next();
        System.out.print("Введите возраст: ");
        int age = readInt(scanner, "");
        System.out.print("Введите email: ");
        String email = scanner.next();

        UserResponse created = userService.create(new CreateUserRequest(name, email, age));
        System.out.println("Добавлен: " + created);
        publisher.publishCreated(created.getEmail());
    }

    private void deleteUser(Scanner scanner) {
        int id = readInt(scanner, "Введите Id: ");
        try {
            String email = userService.getById(id).getEmail();
            userService.delete(id);
            System.out.println("Удалён: " + id);
            publisher.publishDeleted(email);
        } catch (UserNotFoundException e) {
            System.out.println("Пользователь с id=" + id + " не найден");
        }
    }

    private void updateUser(Scanner scanner) {
        int id = readInt(scanner, "Введите id: ");

        UpdateUserRequest request;
        try {
            UserResponse existing = userService.getById(id);
            System.out.println("Текущие данные: " + existing);

            System.out.println("1. Изменить имя");
            System.out.println("2. Изменить возраст");
            System.out.println("3. Изменить email");
            int field = readInt(scanner, "Введите команду: ");

            request = new UpdateUserRequest();
            switch (field) {
                case 1 -> {
                    System.out.print("Введите имя: ");
                    request.setName(scanner.next());
                }
                case 2 -> {
                    System.out.print("Введите возраст: ");
                    request.setAge(readInt(scanner, ""));
                }
                case 3 -> {
                    System.out.print("Введите email: ");
                    request.setEmail(scanner.next());
                }
                default -> {
                    System.out.println("Неизвестная команда");
                    return;
                }
            }
            UserResponse updated = userService.update(id, request);
            System.out.println("Обновлён: " + updated);
        } catch (UserNotFoundException e) {
            System.out.println("Пользователь с id=" + id + " не найден");
        }
    }

    private void findByName(Scanner scanner) {
        System.out.print("Введите имя: ");
        String name = scanner.next();
        try {
            UserResponse found = userService.getByName(name);
            System.out.println(found);
        } catch (UserNotFoundException e) {
            System.out.println("Пользователь с таким именем не найден");
        }
    }

    private void listAll() {
        List<UserResponse> list = userService.getAll();
        if (list.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            list.forEach(System.out::println);
        }
    }

    private void clearAll() {
        userService.clear();
        System.out.println("Список очищен");
    }
}
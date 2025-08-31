package com.maven;

import com.maven.model.User;
import com.maven.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RestTemplateTask implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Начинаем выполнение задачи с RestTemplate ===");
        
        StringBuilder finalCode = new StringBuilder();
        
        try {
            System.out.println("\n1. Получаем список всех пользователей...");
            List<User> users = userService.getAllUsers();
            System.out.println("Получено пользователей: " + users.size());
            users.forEach(user -> System.out.println("  - " + user));
            
            System.out.println("\n2. Создаем пользователя James Brown...");
            User newUser = new User(3L, "James", "Brown", (byte) 25);
            String createResult = userService.createUser(newUser);
            System.out.println("Результат создания: " + createResult);
            if (createResult != null && !createResult.isEmpty()) {
                finalCode.append(createResult);
                System.out.println("Добавлена часть кода: " + createResult);
            }
            
            System.out.println("\n3. Обновляем пользователя на Thomas Shelby...");
            User updateUser = new User(3L, "Thomas", "Shelby", (byte) 25);
            String updateResult = userService.updateUser(updateUser);
            System.out.println("Результат обновления: " + updateResult);
            if (updateResult != null && !updateResult.isEmpty()) {
                finalCode.append(updateResult);
                System.out.println("Добавлена часть кода: " + updateResult);
            }
            
            System.out.println("\n4. Удаляем пользователя с id = 3...");
            String deleteResult = userService.deleteUser(3L);
            System.out.println("Результат удаления: " + deleteResult);
            if (deleteResult != null && !deleteResult.isEmpty()) {
                finalCode.append(deleteResult);
                System.out.println("Добавлена часть кода: " + deleteResult);
            }
            
            System.out.println("\n=== ИТОГОВЫЙ КОД ===");
            System.out.println("Код: " + finalCode.toString());
            System.out.println("Длина кода: " + finalCode.length() + " символов");
            
        } catch (Exception e) {
            System.err.println("Ошибка при выполнении операций: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.exit(0);
    }
}

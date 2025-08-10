package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Ратмир", "Ратм", (byte) 100);
        userService.saveUser("Иван", "Гордиевский", (byte) 99);
        userService.saveUser("Алоха", "Алохов", (byte) 98);
        userService.saveUser("Самуил", "Самуилов", (byte) 97);


        System.out.println("Все пользователи:");
        userService.getAllUsers().forEach(System.out::println);

        userService.cleanUsersTable();

        userService.dropUsersTable();

    }

}


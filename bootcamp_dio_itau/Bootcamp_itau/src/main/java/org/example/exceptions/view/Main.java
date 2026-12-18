package org.example.exceptions.view;

import org.example.exceptions.MenuOption;
import org.example.exceptions.dao.UserDAO;
import org.example.exceptions.model.UserModel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private final static UserDAO userDAO = new UserDAO();

    public static  void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Bem vindo ao cadastro de usuários, selecione a opção desejada:");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Buscar usuário por ID");
        System.out.println("3 - Atualizar usuário");
        System.out.println("4 - Deletar usuário");
        System.out.println("5 - Listar todos os usuários");
        System.out.println("6 - Sair");

        while(true){
            int option = scanner.nextInt();
            scanner.nextLine();
            var selectedOption = MenuOption.values()[option-1];
            switch (selectedOption){
                case SAVE -> {
                    var user=requestUserData(scanner);
                    var createdUser = userDAO.createUser(user);
                    System.out.println("Usuário criado com sucesso: " + createdUser);
                }
                case FIND_BY_ID ->
                {
                    System.out.println("Informe o ID do usuário: ");
                    var id = scanner.nextLong();
                    try {
                        var user = userDAO.getUserById(id);
                        System.out.println("Usuário encontrado: " + user);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
                case UPDATE -> {
                    var user = requestUserUpdateData(scanner);
                    try {
                        var updatedUser = userDAO.updateUser(user.getId(), user);
                        System.out.println("Usuário atualizado com sucesso: " + updatedUser);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
                case DELETE -> {
                    System.out.println("Informe o ID do usuário a ser deletado: ");
                    var id = scanner.nextLong();
                    try {
                        userDAO.deleteUserById(id);
                        System.out.println("Usuário deletado com sucesso.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
                case FIND_ALL -> {
                    var users = userDAO.getAllUsers();
                    if (users.isEmpty()) {
                        System.out.println("Nenhum usuário encontrado.");
                    } else {
                        System.out.println("Lista de usuários:");
                        users.forEach(System.out::println);
                    }
                }
                case EXIT -> {
                    System.out.println("Saindo do programa...");
                    System.exit(0);
                }
                default -> {
                    try {
                        throw new IllegalArgumentException("Opção inválida. Por favor, selecione uma opção válida.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }


            }
        }
    }

    private static UserModel requestUserData(Scanner scanner){
        System.out.println("Informe o nome do usuário: ");
        var name = scanner.nextLine();
        System.out.println("Informe o email do usuário: ");
        var email = scanner.nextLine();
        System.out.println("Informe a data de nascimento do usuário (dd/MM/yyyy): ");
        var birthDateString = scanner.nextLine();
        var formatter= DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var userBirthDate = LocalDate.parse(birthDateString, formatter).atStartOfDay();
        return new UserModel(0, name, email, userBirthDate);
    }

    private static UserModel requestUserUpdateData(Scanner scanner){
        System.out.println("Informe o ID do usuário: ");
        var id = scanner.nextLong();
        scanner.nextLine();
        System.out.println("Informe o nome do usuário: ");
        var name = scanner.nextLine();
        System.out.println("Informe o email do usuário: ");
        var email = scanner.nextLine();
        System.out.println("Informe a data de nascimento do usuário (dd/MM/yyyy): ");
        var birthDateString = scanner.nextLine();
        var formatter= DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var userBirthDate = LocalDate.parse(birthDateString, formatter).atStartOfDay();
        return new UserModel(id, name, email, userBirthDate);
    }
}

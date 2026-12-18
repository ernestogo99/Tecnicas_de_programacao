package org.example.utils.MyGenerics;

import java.util.ArrayList;
import java.util.List;

public class MyGenerics {

    private static final GenericDAO<Integer,UserDomain> userDAO = new UserDAO();

    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(2);
        printList(intList);

        List<String> strList = new ArrayList<>();
        strList.add("Hello");
        strList.add("World");
        printList(strList);


        UserDomain user1 = new UserDomain(1,"Alice", 30);
        UserDomain user2 = new UserDomain(2,"Bob", 25);
        userDAO.save(user1);
        userDAO.save(user2);
        System.out.println("Total users: " + userDAO.count());
        var users=userDAO.findAll();
        System.out.println("User with ID 1: " + userDAO.findById(1));
        var updatedUser=userDAO.update(1, new UserDomain(1, "Alice Smith", 31));
        System.out.println("Updated user: " + updatedUser);
        printList(users);

    }

    private static <T> List<T> printList(List<T> list) {
        for (T element : list) {
            System.out.println(element);
        }
        return list;
    }
}

package org.example.exceptions.dao;

import org.example.exceptions.UserNotFoundException;
import org.example.exceptions.model.UserModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private long nextId = 1;
    private  final List<UserModel> users = new ArrayList();


    public UserModel createUser(UserModel user) {
        user.setId(nextId++);
        users.add(user);
        return user;
    }

    public UserModel getUserById(long id) {
        return users.stream().
                filter(user -> user.getId() == id).
                findFirst().
                orElseThrow(UserNotFoundException::new);
    }

    public UserModel updateUser(long id, UserModel updatedUser) {
        UserModel user = getUserById(id);
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setBirthDate(updatedUser.getBirthDate());
        return user;
    }

    public void deleteUserById(long id) {
        UserModel user = getUserById(id);
        users.remove(user);
    }

    public List<UserModel> getAllUsers() {
        return this.users;
    }



}

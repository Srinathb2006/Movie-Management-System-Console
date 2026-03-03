package service;

import model.User;
import data.DataStore;

public class UserService {

    public User login(String email, String password) {

        for (User user : DataStore.users) {
            if (user.getEmail().equals(email) &&
                user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }
}
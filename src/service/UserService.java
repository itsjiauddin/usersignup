package service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import model.User;

public class UserService {
    private static final String FILE_PATH = "users.txt";

    public boolean setUser(User user){
        return saveUser(user);
    }
    private boolean saveUser(User user){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(user.toString());
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}

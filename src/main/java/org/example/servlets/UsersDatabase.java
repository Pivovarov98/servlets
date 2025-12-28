package org.example.servlets;

import java.util.ArrayList;
import java.util.List;

public class UsersDatabase {

    public List<User> users = new ArrayList<>();

    public UsersDatabase() {
    }

    public void fillDB(){
        users.add(new User(1, "Egor", 27, "Belarus"));
        users.add(new User(2, "Dasha", 24, "Belarus"));
        users.add(new User(3, "Anton", 30, "Latvia"));
    }

    public User getUserByID(String ID) {
        return users.stream()
                .filter(u -> u.getID() == Integer.parseInt(ID))
                .findFirst()
                .orElse(null);
    }
}

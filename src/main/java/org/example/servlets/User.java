package org.example.servlets;

public class User {
    private final int ID;
    private final String name;
    private final int age;
    private final String country;

    public User(int ID, String name, int age, String country) {
        this.ID = ID;
        this.name = name;
        this.age = age;
        this.country = country;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCountry() {
        return country;
    }
}

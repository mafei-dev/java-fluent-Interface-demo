package org.example;

import org.example.eager.api.UserManager;

public class Main {
    public static void main(String[] args) {
        UserManager
                .start()
                .userName("mafei")
                .userId("12")
                .finalizeUser()
                .startTransaction("READ_COMMITTED")
                .save()
                .commit()
                .seeUpdateUser(user -> {
                    System.out.println("Updated user: " + user);
                })
                .viewAllUsers()
                .forEach(user -> {
                    System.out.println("User: " + user);
                });
    }
}
package org.example.eager.api;

import java.util.ArrayList;
import java.util.List;

public class UserRepoImpl implements UserRepo {
    static List<User> users=new ArrayList<>();
    @Override
    public void save(User user) {
        users.add(user);
    }

    @Override
    public List<User> findAll() {
        return users;
    }
}

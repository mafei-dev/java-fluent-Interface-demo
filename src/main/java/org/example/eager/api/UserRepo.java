package org.example.eager.api;

import java.util.List;

interface UserRepo {

    void save(User user);

    List<User> findAll();
}

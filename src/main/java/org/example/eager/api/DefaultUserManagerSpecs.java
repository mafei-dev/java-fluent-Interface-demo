package org.example.eager.api;

import java.util.List;
import java.util.function.Consumer;

public class DefaultUserManagerSpecs implements UserManager.UserManagerSpecs {
    UserRepo userRepo;
    boolean isFinalized = false;
    User user;
    String isolationLevel;
    Throwable throwable;

    DefaultUserManagerSpecs() {
    }

    @Override
    public UserManager.UserManagerSpecs userName(String userName) {
        if (user == null) throw new NullPointerException("User is null. Call withUser() first.");
        if (isFinalized) throw new IllegalStateException("User is finalized. Cannot modify user.");
        user.setName(userName);
        return this;
    }

    @Override
    public UserManager.UserManagerSpecs userId(String userId) {
        if (user == null) throw new NullPointerException("User is null. Call withUser() first.");
        if (isFinalized) throw new IllegalStateException("User is finalized. Cannot modify user.");
        user.setUserId(userId);
        return this;
    }

    @Override
    public UserManager.UserManagerSpecs finalizeUser() {
        this.isFinalized = true;
        return this;
    }

    @Override
    public UserManager.UserManagerSpecs startTransaction(String isolationLevel) {
        this.isolationLevel = isolationLevel;
        if (userRepo == null) {
            this.userRepo = new UserRepoImpl();
        }
        System.out.println("Transaction started with isolation level: " + isolationLevel);
        return this;
    }

    @Override
    public UserManager.UserManagerSpecs commit() {
        System.out.println("Transaction committed with isolation level: " + isolationLevel);
        return this;
    }

    @Override
    public UserManager.UserManagerSpecs save() {
        try {
            this.userRepo.save(user);
        } catch (Exception e) {
            throwable = e;
        }
        return this;
    }


    @Override
    public UserManager.UserManagerSpecs seeUpdateUser(Consumer<User> user) {
        user.accept(this.user);
        return this;
    }

    @Override
    public void done() {
        if (throwable != null) {
            System.out.println("Transaction rolled back due to error: " + throwable.getMessage());
        } else {
            System.out.println("Transaction completed successfully.");
        }
    }

    @Override
    public List<User> viewAllUsers() {
        return this.userRepo.findAll();
    }

    @Override
    public IUserNameStep start() {
        this.user = new User();
        return this;
    }
}

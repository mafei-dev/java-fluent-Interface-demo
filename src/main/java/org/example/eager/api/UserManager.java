package org.example.eager.api;

import java.util.List;
import java.util.function.Consumer;

public class UserManager {
    UserManager() {

    }

    public static IUserNameStep start() {
        return new DefaultUserManagerSpecs().start();
    }

    interface UserManagerStartStep {
        IUserNameStep start();
    }
    public interface UserManagerSpecs extends IFinalizeStep, IUserIdStep, IUserNameStep,UserManagerStartStep {


        UserManagerSpecs userName(String userName);


        UserManagerSpecs finalizeUser();

        UserManagerSpecs startTransaction(String isolationLevel);

        UserManagerSpecs commit();

        UserManagerSpecs save();

        UserManagerSpecs seeUpdateUser(Consumer<User> user);

        void done();

        List<User> viewAllUsers();
    }

}

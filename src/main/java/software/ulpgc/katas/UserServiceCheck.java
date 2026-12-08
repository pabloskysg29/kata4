package software.ulpgc.katas;

import software.ulpgc.katas.domain.model.Gender;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.service.UserService;

import java.util.List;

public class UserServiceCheck {

    public static void main(String[] args) {

        var users = List.of(
                new User("Pablo", Gender.values()[0], 22),
                new User("Dani", Gender.values()[0], 15)
        );

        var service = new UserService(users);

        if (service.report().users().size() != 2)
            throw new AssertionError();

        if (service.findByName("PABLO").isEmpty())
            throw new AssertionError();

        if (service.findByName("missing").isPresent())
            throw new AssertionError();

        System.out.println("UserService : OK");
    }
}

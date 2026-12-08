package software.ulpgc.katas.domain.service;

import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.model.UserReport;
import software.ulpgc.katas.domain.model.UserSummary;

import java.util.List;
import java.util.Optional;

public class UserService {

    private final UserReport report;

    public UserService(List<User> users) {
        this.report = new UserReport(
            List.copyOf(users),
                new UserTransformer().transform(users)
        );
    }

    public UserReport report() {
        return report;
    }

    public Optional<User> findByName(String name) {
        return report.users().stream().filter(user -> user.name().equalsIgnoreCase(name)).findFirst();
    }
}

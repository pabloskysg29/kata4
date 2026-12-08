package software.ulpgc.katas.domain.model;

import java.util.List;

public record UserReport(
    List<User> users,
    UserSummary summary)
{}

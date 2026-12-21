package utility;

import model.Projects;
import model.User;

import java.util.ArrayList;
import java.util.List;

public final class Storage {

    public static final List<User> USERS = new ArrayList<>(List.of(
            new User("user1", "Vasya Pietrov", "vasya@petrov.kacap"),
            new User("user2", "Petya Ivanov", "petya@ivanov.kacap")
    ));

    public static final List<Projects> PROJECTS = List.of(
            new Projects("project1", USERS.getFirst(), "user1", "project Vasiliya"),
            new Projects("project2", USERS.getLast(), "user2", "project Petya")
    );
}

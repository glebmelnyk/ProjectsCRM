//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        String username = "john_doe";
        String email = "john_doe@example.com";

        String userId = userService.createUser(username, email);


        System.out.println("User created with ID: " + userId);

        Storage.USERS.forEach(System.out::println);
    }
}
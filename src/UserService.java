public interface UserService {
    String createUser(String username, String email);

    void deleteUser(String id);

    void updateUser(String id, String newName, String newEmail);
}

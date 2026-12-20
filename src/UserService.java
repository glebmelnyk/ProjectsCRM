public interface UserService {
    ProcessResult<String> createUser(String username, String email);

    ProcessResult<Void> deleteUser(String id);

    ProcessResult<User> updateUser(String id, String newName, String newEmail);


}

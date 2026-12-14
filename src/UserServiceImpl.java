import java.util.UUID;

public class UserServiceImpl implements UserService{

    @Override
    public String createUser(String username, String email) {

        User user = new User();

        user.setId(UUID.randomUUID().toString());
        user.setName(username);
        user.setEmail(email);

        Storage.USERS.add(user);

        return user.getId();
    }

    @Override
    public void deleteUser(String id){
        User userToRemove = null;
        for(User user: Storage.USERS){
            if(user.getId().equals(id)){
                userToRemove = user;
                break;
            }
        }
        if(userToRemove!=null) {
            Storage.USERS.remove(userToRemove);
        }else{
            System.out.println("User with this ID doesn't exist, please try again");
        }
    }

    @Override
    public void updateUser(String id, String newName, String newEmail) {

        User userToUpd = null;
        boolean emailExists = false;

        for (User user : Storage.USERS) {
            if (user.getId().equals(id)) {
                userToUpd = user;
                break;
            }
        }

        if (userToUpd == null) {
            System.out.println("User with this ID doesn't exist, please try again");
            return;
        }

        if (newEmail != null) {

            for(User userEmail : Storage.USERS){
                if(userEmail == userToUpd){
                    continue;
                }
                if(userEmail.getEmail().equals(newEmail)){
                    emailExists = true;
                    break;
                }
            }
            
            if (emailExists){
                System.out.println("This email already exists, please try again");
                return;
            }else{
                userToUpd.setEmail(newEmail);
            }
        }

        if (newName != null) {
            userToUpd.setName(newName);
        }
    }
}





//package service;
//
//import model.User;
//import process.ProcessResult;
//import process.ProcessResultStatus;
//import utility.Storage;
//
//import java.util.Comparator;
//import java.util.List;
//import java.util.UUID;
//
//public class UserServiceImpl implements UserService {
//
//    @Override
//    public ProcessResult<String> createUser(String username, String email) {
//
//        User user = new User();
//
//        user.setId(UUID.randomUUID().toString());
//        user.setName(username);
//        user.setEmail(email);
//
//        Storage.USERS.add(user);
//
//        return ProcessResult.result(user.getId(), ProcessResultStatus.CREATED);
//
//    }
//
//    @Override
//    public ProcessResult<Void> deleteUser(String id) {
//        ProcessResult<Void> result = ProcessResult.result(null, null);
//        ProcessResultStatus status;
//        User userToRemove = null;
//
//        for (User user : Storage.USERS) {
//            if (user.getId().equals(id)) {
//                userToRemove = user;
//            }
//        }
//        if (userToRemove != null) {
//            Storage.USERS.remove(userToRemove);
//            status = ProcessResultStatus.DELETED;
//            String message = ProcessResultStatus.DELETED.getDescription().formatted(userToRemove.getId());
//            result.setMessage(message);
//        } else {
//            status = ProcessResultStatus.FAILED;
//            System.out.println("model.User with this ID doesn't exist, please try again");
//        }
//        result.setStatus(status);
//        return result;
//    }
//
//    @Override
//    public ProcessResult<User> updateUser(String id, String newName, String newEmail) {
//
//        User userToUpd = null;
//        boolean emailExists = false;
//
//        for (User user : Storage.USERS) {
//            if (user.getId().equals(id)) {
//                userToUpd = user;
//            }
//        }
//
//        if (userToUpd == null) {
//            System.out.println("model.User with this ID doesn't exist, please try again");
//            return ProcessResult.failedProcessResult(null);
//        }
//
//        if (newEmail != null) {
//            List<User> userList = Storage.USERS.stream().sorted(Comparator.comparing(User::getEmail)).toList();
//            for (User user : userList) {
//                if (user.getEmail().equals(userToUpd.getEmail())) {
//                    user.setName("Jopa");
//                    continue;
//                }
//                if (newEmail.equals(user.getEmail())) {
//                    emailExists = true;
//                    break;
//                }
//
//            }
//
//            if (emailExists) {
//                System.out.println("This email already exists, please try again");
//                return ProcessResult.failedProcessResult(null);
//            } else {
//                userToUpd.setEmail(newEmail);
//            }
//        }
//
//        if (newName != null) {
//            userToUpd.setName(newName);
//        }
//        return ProcessResult.result(userToUpd, ProcessResultStatus.UPDATED);
//    }
//}
//
//
//
//

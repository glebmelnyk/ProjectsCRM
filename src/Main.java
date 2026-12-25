import metadata.UserMetaData;
import model.Car;
import metadata.CarMetaData;
import model.User;
import myjdbc.MetaDataRegistry;
import myjdbc.MyJdbcQueryService;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        UserService userService = new UserServiceImpl();
//
//        String username = "john_doe";
//        String email = "john_doe@example.com";
//
//        ProcessResult<String> userId = userService.createUser(username, email);
//        System.out.println(userId.getMessage());
//
//        System.out.println("model.User created with ID: " + userId);
//
//        Storage.USERS.forEach(System.out::println);
//
//        String username1 = "gleb_m";
//        String email1 = "";
//
//        ProcessResult<String> userId1 = userService.createUser(username1, email1);
//
//        userService.updateUser(userId1.getValue(), "Zalupa", "jopa@mail.ua");
//
//        Storage.USERS.forEach(System.out::println);
//
//        System.out.println(userId1.isValid());
//
//        ProcessResult<Void> voidProcessResult = userService.deleteUser(userId.getValue());
//
//        System.out.println(voidProcessResult.getMessage());




//        MyJdbcQueryService.testInsertQuery();
//        MyJdbcQueryService.testSelectQuery().forEach(System.out::println);
//        MyJdbcQueryService.example();
//        User user = MyJdbcQueryService.example2(User.class, 12L);
//        Car car = MyJdbcQueryService.example2(Car.class, 13L);
//
//        System.out.println(user);
//        System.out.println(car);
        MetaDataRegistry metaDataRegistry = new MetaDataRegistry();
        metaDataRegistry.registerMetaData(new UserMetaData());
        metaDataRegistry.registerMetaData(new CarMetaData());
        MyJdbcQueryService myJdbcQueryService = new MyJdbcQueryService(metaDataRegistry);



        List<Car> maps = myJdbcQueryService.genericSelectQuery(Car.class);
        maps.forEach(System.out::println);


        List<User> users = myJdbcQueryService.genericSelectQuery(User.class);
        users.forEach(System.out::println);

        Car car1 = new Car();
        car1.setBrand("Mashina");
        car1.setModel("BBB");
        car1.setYear(1987);

        myJdbcQueryService.genericInsertQuery(car1);
        List<Car> maps2 = myJdbcQueryService.genericSelectQuery(Car.class);
        maps2.forEach(System.out::println);





    }
}
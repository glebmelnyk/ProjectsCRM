package myjdbc;

import model.Car;
import model.DataBaseModel;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MyJdbcQueryService {

    static final List<DataBaseModel> dbm = List.of(new User("user1", "Vasya Pietrov", "vasya@petrov.kacap", 13L),
                                                   new Car("Audi", "NiggaWagon", 2015, 12L));

    public static List<Car> testSelectQuery(){
        String sql = "select * from cars;";
        List<Car> cars = new ArrayList<>();
        try(Connection connection = MyJdbcConnection.connection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
        ){
            while(resultSet.next()){
                String brand = resultSet.getObject("brand", String.class);
                String model = resultSet.getObject("model", String.class);
                Integer year = resultSet.getObject("year", Integer.class);
                Car car = new Car(brand, model, year);
                cars.add(car);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return cars;
    }

    public static void testInsertQuery(){
        Car carDef = new Car("Audi", "NiggaWagon", 2015);
        String sql = "insert into cars(brand, model, year) values (?,?,?);";
        try(Connection connection = MyJdbcConnection.connection();
            PreparedStatement statement = connection.prepareStatement(sql);
        ){
            statement.setObject(1,carDef.getBrand());
            statement.setObject(2,carDef.getModel());
            statement.setObject(3,carDef.getYear());
            statement.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void example(){
        List<DataBaseModel> dbm = new ArrayList<>();
        User user = new User("user1", "Vasya Pietrov", "vasya@petrov.kacap", 13L);
        Car car = new Car("Audi", "NiggaWagon", 2015, 12L);
        dbm.add(car);
        dbm.add(user);
        dbm.forEach(o-> System.out.println(o.id()));
    }

    public static <T extends DataBaseModel> T example2(Class<T> type, Long id){
        for (DataBaseModel dataBaseModel: dbm){
            if(type.isInstance(dataBaseModel)){
                return type.cast(dataBaseModel);
            }
        }
        return null;
    }


}

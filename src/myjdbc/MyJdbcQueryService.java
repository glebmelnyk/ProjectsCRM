package myjdbc;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

public class MyJdbcQueryService {

      private final MetaDataRegistry metaDataRegistry;

    public MyJdbcQueryService(MetaDataRegistry metaDataRegistry) {
        this.metaDataRegistry = metaDataRegistry;
    }
//    public static List<Car> testSelectQuery() {
//        String sql = "select * from cars;";
//        List<Car> cars = new ArrayList<>();
//        try (Connection connection = MyJdbcConnection.connection();
//             PreparedStatement statement = connection.prepareStatement(sql);
//             ResultSet resultSet = statement.executeQuery();
//        ) {
//            while (resultSet.next()) {
//                String brand = resultSet.getObject("brand", String.class);
//                String model = resultSet.getObject("model", String.class);
//                Integer year = resultSet.getObject("year", Integer.class);
//                Car car = new Car(brand, model, year);
//                cars.add(car);
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return cars;
//    }

    public <T extends DataBaseModel> List<T> genericSelectQuery(Class<T> clazz) {
        DataBaseModelMetaData<?> metaData = metaDataRegistry.getMetaData(clazz);
        String sql = "select * from %s".formatted(metaData.getTableName());
        List<T> obj = new ArrayList<>();
        try (Connection connection = MyJdbcConnection.connection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery();
        ) {
            obj.addAll(mapRows(resultSet, clazz));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return obj;
    }

    private <T extends DataBaseModel> List<T> mapRows(ResultSet rs, Class<T> clazz) throws SQLException {
        List<T> objects = new ArrayList<>();
        DataBaseModelMetaData<?> metaData = metaDataRegistry.getMetaData(clazz);
        while (rs.next()) {
            Map<String, Object> objectValues = new HashMap<>();
            for (String columnName : metaData.getColumnNames()) {
                objectValues.put(columnName, rs.getObject(columnName));
            }
            objects.add(clazz.cast(metaData.mapToDataBaseModel(objectValues)));
        }
        return objects;
    }

    public <T extends DataBaseModel> void genericInsertQuery(T t){
        DataBaseModelMetaData<?> metaData = metaDataRegistry.getMetaData(t.getClass());
        List<String> columnNames = new ArrayList<>();
        List<Object> values = new ArrayList<>();
        for(var entry : t.getValues().entrySet()){
            columnNames.add(entry.getKey());
            values.add(entry.getValue());
        }
        String concatinatedTableFields = String.join(",", columnNames);
        String concatinatedQuestionMark = String.join(",", Collections.nCopies(values.size(), "?"));
        String sql = "insert into %s (%s) values (%s);".formatted(metaData.getTableName(), concatinatedTableFields, concatinatedQuestionMark);
        try(Connection connection = MyJdbcConnection.connection();
            PreparedStatement statement = connection.prepareStatement(sql);
        ){
            for(int i=0;i<values.size();i++){
                statement.setObject(i+1, values.get(i));
            }
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

//    public static void testInsertQuery() {
//        Car carDef = new Car("Audi", "NiggaWagon", 2015);
//        String sql = "insert into cars(brand, model, year) values (?,?,?);";
//        try (Connection connection = MyJdbcConnection.connection();
//             PreparedStatement statement = connection.prepareStatement(sql);
//        ) {
//            statement.setObject(1, carDef.getBrand());
//            statement.setObject(2, carDef.getModel());
//            statement.setObject(3, carDef.getYear());
//            statement.executeUpdate();
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public static void example() {
//        List<DataBaseModel> dbm = new ArrayList<>();
//        User user = new User("user1", "Vasya Pietrov", "vasya@petrov.kacap", 13L);
//        Car car = new Car("Audi", "NiggaWagon", 2015, 12L);
//        dbm.add(car);
//        dbm.add(user);
//        dbm.forEach(o -> System.out.println(o.id()));
//    }

//    public static <T extends DataBaseModel> T example2(Class<T> type, Long id) {
//        for (DataBaseModel dataBaseModel : dbm) {
//            if (type.isInstance(dataBaseModel)) {
//                return type.cast(dataBaseModel);
//            }
//        }
//        return null;
//    }


}

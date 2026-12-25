package metadata;

import model.Car;
import myjdbc.DataBaseModelMetaData;

import java.util.List;
import java.util.Map;

public class CarMetaData extends DataBaseModelMetaData<Car> {

    public static final String BRAND = "brand";
    public static final String MODEL = "model";
    public static final String YEAR = "year";
    private static final List<String> COLUMN_LIST = List.of(BRAND, MODEL, YEAR);

    @Override
    public String getTableName() {
        return "cars";
    }

    @Override
    public List<String> getColumnNames() {
        return COLUMN_LIST;
    }

    @Override
    public Car mapToDataBaseModel(Map<String, Object> map) {
        return new Car(map);
    }

    @Override
    public Class<Car> getClazz() {
        return Car.class;
    }

}

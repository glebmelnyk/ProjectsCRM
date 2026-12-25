package metadata;

import model.User;
import myjdbc.DataBaseModelMetaData;

import java.util.List;
import java.util.Map;

public class UserMetaData extends DataBaseModelMetaData<User> {
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String EMAIL = "email";
    public static final List<String> COLUMN_LIST = List.of(ID, NAME, EMAIL);

    @Override
    public String getTableName() {
        return "users";
    }

    @Override
    public List<String> getColumnNames() {
        return COLUMN_LIST;
    }

    @Override
    public User mapToDataBaseModel(Map<String, Object> map) {
        return new User(map);
    }

    @Override
    public Class<User> getClazz() {
        return User.class;
    }

}

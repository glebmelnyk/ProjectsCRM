package myjdbc;

import java.util.List;
import java.util.Map;

public abstract class DataBaseModelMetaData <T extends DataBaseModel>
{
    public abstract String getTableName();

    public abstract List<String> getColumnNames();

    public abstract T mapToDataBaseModel(Map<String, Object> map);

    public abstract Class<T> getClazz();
}

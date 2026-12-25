package myjdbc;

import java.util.HashMap;
import java.util.Map;

public abstract class DataBaseModel {

    private final Map<String, Object> values = new HashMap<>();

    protected DataBaseModel(Map<String, Object> values) {
        this.values.putAll(values);
    }

    protected  DataBaseModel(){}

    public abstract Integer id();

    protected Object getValue(String key){
        return this.values.get(key);
    }

    protected  void setValue(String key, Object t){
        this.values.put(key, t);
    }

    public Map<String, Object> getValues() {
        return values;
    }
}

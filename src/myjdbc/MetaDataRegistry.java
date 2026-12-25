package myjdbc;

import java.util.HashMap;
import java.util.Map;

public class MetaDataRegistry{
    private final Map<Class<? extends DataBaseModel>, DataBaseModelMetaData<?>> registryMap = new HashMap<>();

    public void registerMetaData(DataBaseModelMetaData<?> metaData){
        this.registryMap.put(metaData.getClazz(), metaData);
    }

    public DataBaseModelMetaData<?> getMetaData(Class<? extends DataBaseModel> key){
        return registryMap.get(key);
    }
}

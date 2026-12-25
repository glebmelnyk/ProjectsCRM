package model;

import metadata.UserMetaData;
import myjdbc.DataBaseModel;

import java.util.Map;

public class User extends DataBaseModel {

    public User(Map<String, Object> values) {
        super(values);
    }

    @Override
    public Integer id() {
        return (Integer) super.getValue(UserMetaData.ID) ;
    }

    public void setId(Integer id) {
        super.setValue(UserMetaData.ID, id);
    }

    public String getName() {
        return (String) super.getValue(UserMetaData.NAME);
    }

    public void setName(String name) {
        super.setValue(UserMetaData.NAME, name);
    }

    public String getEmail() {
        return (String) super.getValue(UserMetaData.EMAIL);
    }

    public void setEmail(String email) {
        super.setValue(UserMetaData.EMAIL, email);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id() + '\'' +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }

}

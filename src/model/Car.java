package model;

import metadata.CarMetaData;
import myjdbc.DataBaseModel;

import java.util.Map;

public class Car extends DataBaseModel {

    private Integer id;



    public Car(Map<String, Object> values){
        super (values);
    }

    public Car(){}

    public String getBrand() {
        return (String) super.getValue(CarMetaData.BRAND);
    }

    public void setBrand(String brand) {
        super.setValue(CarMetaData.BRAND, brand);
    }

    public String getModel() {
        return (String) super.getValue(CarMetaData.MODEL);
    }

    public void setModel(String model) {
        super.setValue(CarMetaData.MODEL, model);
    }

    public Integer getYear() {
        return (Integer) super.getValue(CarMetaData.YEAR);
    }

    public void setYear(Integer year) {
        super.setValue(CarMetaData.YEAR, year);
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                ", year='" + getYear() + '\'' +
                '}';
    }

    @Override
    public Integer id() {
        return this.id;
    }

}

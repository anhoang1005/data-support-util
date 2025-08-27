package io.github.anhoang1005.model;

import io.github.anhoang1005.enums.DataType;

public class DataDetail {

    private Object value;
    private DataType dataType;
    private String identifier;

    public DataDetail(Object value, DataType dataType, String identifier) {
        this.value = value;
        this.dataType = dataType;
        this.identifier = identifier;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public DataType getDataType() {
        return dataType;
    }

    public void setDataType(DataType dataType) {
        this.dataType = dataType;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
}

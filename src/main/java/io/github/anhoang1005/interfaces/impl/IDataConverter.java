package io.github.anhoang1005.interfaces.impl;

import io.github.anhoang1005.enums.DataType;
import io.github.anhoang1005.enums.StringType;
import io.github.anhoang1005.interfaces.DataConverter;
import io.github.anhoang1005.model.DataDetail;
import io.github.anhoang1005.utils.Constants;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

public class IDataConverter implements DataConverter {

    //Detected number type: short, int, long, float, double, BigInteger, BigDecimal
    @Override
    public DataDetail convertNumberTypeFromString(String value){

        if(value == null){ throw new IllegalArgumentException("Cannot convert null to number type");}
        if(value.isEmpty()){ throw new IllegalArgumentException("Cannot convert empty string to number type");}

        Object obj = null;
        DataDetail dataDetail = null;
        boolean stop = false;
        try{
            obj = Short.parseShort(value);
            if(obj instanceof Short){ dataDetail = new DataDetail(obj, DataType.SHORT, null); stop = true; }
        } catch (Exception ignored){}

        if (!stop){
            try{
                obj = Integer.parseInt(value);
                if(obj instanceof Integer){ dataDetail = new DataDetail(obj, DataType.INTEGER, null); stop = true; }
            } catch (Exception ignored){}
        }

        if (!stop){
            try{
                obj = Long.parseLong(value);
                if(obj instanceof Long){ dataDetail = new DataDetail(obj, DataType.LONG, null); stop = true; }
            } catch (Exception ignored){}
        }

        if (!stop) {
            try {
                obj = new BigInteger(value);
                if (obj instanceof BigInteger) { dataDetail = new DataDetail(obj, DataType.BIGINTEGER, null); stop = true; }
            } catch (Exception ignored) {
            }
        }

        if (!stop){
            try{
                if(value.length() <= 15 && !value.contains("e") && !value.contains("E")) {
                    obj = Float.parseFloat(value);
                    dataDetail = new DataDetail(obj, DataType.FLOAT, null);
                    stop = true;
                }
            } catch (Exception ignored){}
        }

        if (!stop){
            try{
                if(value.length() <= 16) {
                    obj = Double.parseDouble(value);
                    dataDetail = new DataDetail(obj, DataType.DOUBLE, null);
                    stop = true;
                }
            } catch (Exception ignored){}
        }

        if (!stop) {
            try {
                obj = new BigDecimal(value);
                if (obj instanceof BigDecimal) { dataDetail = new DataDetail(obj, DataType.BIGDECIMAL, null); stop = true; }
            } catch (Exception ignored) {
            }
        }
        if(!stop){
            throw new IllegalArgumentException(String.format("Cannot convert '%s' to number type", value));
        } else{
            return dataDetail;
        }
    }

    @Override
    public String localDateTimeToString(String value) {
        return "";
    }

    @Override
    public String localDateToString(String value) {
        return "";
    }

    @Override
    public String localTimeToString(String value) {
        return "";
    }

    @Override
    public Long LocalDateTimeToTimestamp(LocalDateTime value) {
        return 0L;
    }
}

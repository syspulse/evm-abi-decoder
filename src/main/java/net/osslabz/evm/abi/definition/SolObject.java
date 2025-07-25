package net.osslabz.evm.abi.definition;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import net.osslabz.evm.abi.util.ByteUtil;

import java.lang.reflect.Array;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SolObject {
    private final String typeName;
    private final Object value;
    public SolObject(String typeName, Object value) {
        this.typeName = typeName;
        this.value = value;
    }

    public String getTypeName() {
        return typeName;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "SolObject(" + "typeName='" + typeName + ',' + "value=" + value + ')';
    }
}

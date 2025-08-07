package com.topedu.Interpreter;

import java.util.Map;


/**
 *  Terminal Expression
 *  It returns the actual value.
 */
public class VarExpression extends Expression{

    private String key;

    public VarExpression(String key){
        this.key = key;
    }

    @Override
    public Integer interpret(Map<String, Integer> valueMap) {
        return valueMap.get(key);
    }
}

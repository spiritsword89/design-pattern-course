package com.topedu.Interpreter;

import java.util.Map;

public abstract class Expression {

    // valueMap contains key : value
    // for example, a = 10, b = 20, c = 25
    public abstract Integer interpret(Map<String, Integer> valueMap);
}

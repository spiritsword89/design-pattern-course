package com.topedu.Interpreter;

import java.util.Map;

public class SubExpression extends SymbolExpression {
    public SubExpression(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public Integer interpret(Map<String, Integer> valueMap) {
        return super.left.interpret(valueMap) - super.right.interpret(valueMap);
    }
}

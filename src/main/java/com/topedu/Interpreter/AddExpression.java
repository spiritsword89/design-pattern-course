package com.topedu.Interpreter;

import java.util.Map;

/**
 * Expression of adding up values
 */
public class AddExpression extends SymbolExpression {

    public AddExpression(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public Integer interpret(Map<String, Integer> valueMap) {
        return super.left.interpret(valueMap) + super.right.interpret(valueMap);
    }
}

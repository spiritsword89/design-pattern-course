package com.topedu.Interpreter;

import java.util.Map;

/**
 *  5 + 8
 */
public class SymbolExpression extends Expression {

    protected Expression left; // usually terminal expression
    protected Expression right; // usually terminal expression

    public SymbolExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public Integer interpret(Map<String, Integer> valueMap) {
        return 0;
    }
}

package com.topedu.Interpreter;

import java.util.Map;
import java.util.Stack;

public class Calculator {
    private Expression expression;

    // a+b or a-b
    public Calculator(String expStr) {

        // Expression: a+b+c
        Stack<Expression> stack = new Stack<>();

        //[a,+,b,+,c]
        char[] charArray = expStr.toCharArray();

        Expression left = null;
        Expression right = null;

        for(int i = 0; i < charArray.length; i++) {
            switch(charArray[i]) {
                case '+':
                    left = stack.pop(); // 2: VarExpression(a) Terminal Expression; 3: AddExpression(a + b) Non-terminal Expression
                    right = new VarExpression(String.valueOf(charArray[++i]));// 2: (i = 2, char = b); 3: (i = 4, char = c)
                    stack.push(new AddExpression(left, right)); // AddExpression(AddExpression, VarExpression)
                    break;
                case '-':
                    left = stack.pop();
                    right = new VarExpression(String.valueOf(charArray[++i]));
                    stack.push(new SubExpression(left, right));
                    break;
                default:
                    stack.push(new VarExpression(String.valueOf(charArray[i])));
                    break;
            }
        }
        this.expression = stack.pop();
    }

    public int run(Map<String, Integer> varMap) {
        return this.expression.interpret(varMap);
    }
}

package com.topedu.Interpreter;

import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

public class SpringDemo {
    public static void main(String[] args) {
        SpelExpressionParser spelExpressionParser = new SpelExpressionParser();
//        Expression expression = spelExpressionParser.parseExpression("'Hello World'.toUpperCase()");
//        String value = expression.getValue(String.class);
//        System.out.println(value);

        Person vivi = new Person("Vivi", 16);
        StandardEvaluationContext context = new StandardEvaluationContext(vivi);
        Expression expression2 = spelExpressionParser.parseExpression("name");
        String value2 = expression2.getValue(context, String.class);
        System.out.println(value2);
    }
}

class Person{
    private String name;
    private Integer age;

    public Person(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
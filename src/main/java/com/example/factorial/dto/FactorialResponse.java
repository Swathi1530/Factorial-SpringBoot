
package com.example.factorial.dto;

public class FactorialResponse {

    private int number;
    private long factorial;

    public FactorialResponse(int number, long factorial) {
        this.number = number;
        this.factorial = factorial;
    }

    public int getNumber() {
        return number;
    }

    public long getFactorial() {
        return factorial;
    }
}

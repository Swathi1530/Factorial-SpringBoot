
package com.example.factorial.service;

import org.springframework.stereotype.Service;

@Service
public class FactorialService {

    public long calculateFactorial(int num) {

        long fact = 1;

        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }

        return fact;
    }
}

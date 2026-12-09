
package com.example.factorial.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.factorial.dto.FactorialRequest;
import com.example.factorial.dto.FactorialResponse;
import com.example.factorial.service.FactorialService;

@RestController
@RequestMapping("/api")
public class FactorialController {

    private final FactorialService factorialService;

    public FactorialController(FactorialService factorialService) {
        this.factorialService = factorialService;
    }

    @PostMapping("/factorial")
    public FactorialResponse calculateFactorial(
            @RequestBody FactorialRequest request) {

        int num = request.getNumber();

        if (num < 0 || num > 20) {
            throw new IllegalArgumentException(
                "Enter a number between 0 and 20"
            );
        }

        long fact = factorialService.calculateFactorial(num);

        return new FactorialResponse(num, fact);
    }
}

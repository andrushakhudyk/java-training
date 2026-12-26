package com.example.demo;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ControllerAdvice;

@RestController
@ControllerAdvice
public class ControllerAdvised {
    public String handleException(Exception e) {
        System.out.println("An error occurred: " + e.getMessage());
        return "An error occurred: " + e.getMessage();
    }

    public String handleArithmeticException(ArithmeticException e) {
        System.out.println("Arithmetic error: " + e.getMessage());
        return "Arithmetic error: " + e.getMessage();
    }

    public String handleIllegalArgumentException(IllegalArgumentException e) {
        System.out.println("Illegal argument: " + e.getMessage());
        return "Illegal argument: " + e.getMessage();
    }

    public String handleNullPointerException(NullPointerException e) {
        System.out.println("Null pointer error: " + e.getMessage());
        return "Null pointer error: " + e.getMessage();
    }

    public String handleIndexOutOfBoundsException(IndexOutOfBoundsException e) {
        System.out.println("Index out of bounds: " + e.getMessage());
        return "Index out of bounds: " + e.getMessage();
    }

    public String handleRuntimeException(RuntimeException e) {
        System.out.println("Runtime error: " + e.getMessage());
        return "Runtime error: " + e.getMessage();
    }
}

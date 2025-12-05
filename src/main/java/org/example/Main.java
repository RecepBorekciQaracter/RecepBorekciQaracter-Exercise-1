package org.example;

public class Main {
    static void main() {
        int result = addNums(3, 5, 6);
        IO.println(String.valueOf(result));

        int subtraction = subtractNums(15, 7);
        IO.println(String.valueOf(subtraction));

    }

    // Addition function that adds 3 numbers and returns the result as integer.
    static int addNums(int a, int b, int c) {
        return a + b + c;
    }

    // Subtraction function that subtracts 2 numbers and returns the result as integer.
    static int subtractNums(int a, int b) {
        return a - b;
    }
}

package org.example;

import org.testng.annotations.Test;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static class TC_01 {

        @Test
        public void sample()
        {
            System.out.println("hello");
        }
    }
}
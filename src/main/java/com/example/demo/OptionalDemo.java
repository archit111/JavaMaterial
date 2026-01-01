package com.example.demo;

import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        String words[] = new String[10];
        Optional<String> checkNull = Optional.ofNullable(words[5]);

        if (checkNull.isPresent()){
            System.out.println(words[5].toLowerCase());
        }else{
            System.out.println("word is nullable");
        }

    }
}

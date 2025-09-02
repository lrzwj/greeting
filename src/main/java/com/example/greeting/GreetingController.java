package com.example.greeting;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.*;

@RestController
public class GreetingController {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();
    private List<Integer> numbers = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));


    @GetMapping("/greeting") //http://localhost:8080/greeting?name=User
    public Greeting greeting(@RequestParam(value = "name", defaultValue = "World") String name) {
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }

    @PostMapping("/post") //http://localhost:8080/post
    public String post(@RequestParam String name) {
        return String.format(template, name);
    }

    @DeleteMapping("delete")  //http://localhost:8080/delete
    public String delete(@RequestParam int number) {
        numbers.remove(numbers.indexOf(number));
        return numbers.toString();
    }
}

package com.example.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {

    @GetMapping({
            "/hello/{name}",
            "/hello/{name}/{city}",
            "/hello/{name}/{city}/{college}",
            "/hello/{name}/{city}/{college}/{age}"
    })
    public String sayHello(
            @PathVariable String name,
            @PathVariable(required = false) String city,
            @PathVariable(required = false) String college,
            @PathVariable(required = false) Integer age
    ) {

        String msg = "Hi I am " + name;

        if (city != null) {
            msg += ", from " + city;
        }

        if (college != null) {
            msg += ", welcome to " + college;
        }

        if (age != null) {
            msg += " at age of " + age;
        }

        return msg + "!";
    }
}

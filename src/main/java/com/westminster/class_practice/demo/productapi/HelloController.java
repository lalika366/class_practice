package com.westminster.class_practice.demo.productapi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;

@RestController
public class HelloController {

    @GetMapping("/getAddress/{city}")
    public String getAddress(@PathVariable  String city){
        Address address = new Address(
                1,
                "Mony",
                "Lalitpur",
                "kupondole",
                "Nepal");
        return address.getFullAddress();


    }

    @GetMapping("/")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/getperson")
    public String personAge(@RequestParam int year, @RequestParam int month, @RequestParam int day) {
        Person person = new Person(123, "mony", LocalDate.of(year, month, day));
        return person.calculateAge();
    }

}



















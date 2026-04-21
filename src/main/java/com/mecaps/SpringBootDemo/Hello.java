package com.mecaps.SpringBootDemo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/Hello")
public class Hello {

    @GetMapping("/get")
    public String getGreet() {


        System.out.println("Hello");
        return "Hey spring DEV!";
    }

    @GetMapping
    public String sumoftwo() {
        int sum = 50 + 90;
        return "Sum of two number : " + sum;

    }

}
//end point
//http;//localhost:8080/hello/get
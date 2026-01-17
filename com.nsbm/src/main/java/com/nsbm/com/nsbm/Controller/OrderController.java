package com.nsbm.com.nsbm.Controller;

import com.nsbm.com.nsbm.model.OrderModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/order")
public class OrderController {
    //@Autowired
    //private OrderRepository orderRepository;
    @GetMapping(value = "/wecome")
    public String welcome(){
        return "Welcome to Order Service";

    }
    @GetMapping(value = "/students")
    public OrderModel getStudents(){
        return new OrderModel(1,"burger",4);

    }
}

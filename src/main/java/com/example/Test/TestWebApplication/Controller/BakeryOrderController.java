package com.example.Test.TestWebApplication.Controller;

import com.example.Test.TestWebApplication.Model.BakeryOrder;
import com.example.Test.TestWebApplication.Service.BakeryOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BakeryOrderController {
    @Autowired
    private BakeryOrderService bakeryOrderService;

    @GetMapping("/orders")
    public List<BakeryOrder> getAllOrders(){
        return bakeryOrderService.getAllOrders();
    }

    @PostMapping("/orders")
    public void createOrder(@RequestBody BakeryOrder bakeryOrder){
        bakeryOrderService.saveOrder(bakeryOrder);
    }

    @PutMapping("/orders/{id}")
    public void updateOrders(@PathVariable Long id, @RequestBody BakeryOrder updatedOrder){
        bakeryOrderService.updateOrder(id, updatedOrder);
    }

    @DeleteMapping("/orders/{id}")
    public void deleteOrder(@PathVariable Long id){
        bakeryOrderService.deleteOrder(id);
    }
}

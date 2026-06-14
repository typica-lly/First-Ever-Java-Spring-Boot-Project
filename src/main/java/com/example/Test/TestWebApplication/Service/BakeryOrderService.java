package com.example.Test.TestWebApplication.Service;

import com.example.Test.TestWebApplication.Model.BakeryOrder;
import com.example.Test.TestWebApplication.Repository.BakeryOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BakeryOrderService {
    @Autowired
    private BakeryOrderRepository bakeryOrderRepository;

    public List<BakeryOrder> getAllOrders(){
        return bakeryOrderRepository.findAll();
    }

    public void saveOrder(BakeryOrder bakeryOrder){
        if(bakeryOrder.getQuantity() < 1)
            bakeryOrder.setQuantity(1);
        bakeryOrderRepository.save(bakeryOrder);
    }

    public void deleteOrder(Long id){
        bakeryOrderRepository.deleteById(id);
    }

    public void updateOrder(Long id, BakeryOrder updatedOrder){
        updatedOrder.setId(id);
        if(updatedOrder.getQuantity() < 1)
            updatedOrder.setQuantity(1);
        bakeryOrderRepository.save(updatedOrder);
    }
}

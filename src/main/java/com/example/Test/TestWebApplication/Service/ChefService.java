package com.example.Test.TestWebApplication.Service;

import com.example.Test.TestWebApplication.Model.BakeryOrder;
import com.example.Test.TestWebApplication.Model.Chef;
import com.example.Test.TestWebApplication.Repository.BakeryOrderRepository;
import com.example.Test.TestWebApplication.Repository.ChefRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefService {

    @Autowired
    private ChefRepository chefRepository;

    public List<Chef> getAllChefs(){
        return chefRepository.findAll();
    }

    public void saveChef(Chef chef){
        if (chef.getOrders() != null){
            for (BakeryOrder order : chef.getOrders()){
                order.setChef(chef);
            }
        }
        chefRepository.save(chef);
    }
}

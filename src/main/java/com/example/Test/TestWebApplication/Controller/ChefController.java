package com.example.Test.TestWebApplication.Controller;

import com.example.Test.TestWebApplication.Model.Chef;
import com.example.Test.TestWebApplication.Service.ChefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ChefController {
    @Autowired
    private ChefService chefService;

    @GetMapping("/chefs")
    public List<Chef> getAllChefs(){
        return chefService.getAllChefs();
    }

    @PostMapping("/chefs")
    public void createChef(@RequestBody Chef chef){
        chefService.saveChef(chef);
    }
}

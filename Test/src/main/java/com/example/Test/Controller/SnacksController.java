package com.example.Test.Controller;

import com.example.Test.Model.Snacks;
import com.example.Test.Service.SnacksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SnacksController {

    @Autowired
    private SnacksService snackser;

    @GetMapping("/get")
    public List<Snacks>getsnack(){
        return snackser.getsnack();
    }
    @PostMapping("/add")
    public Snacks addsnack(@RequestBody Snacks snacks){
        return snackser.addsnack(snacks);
    }
    @DeleteMapping("/del/{id}")
    public String deletesnack(@PathVariable Long id){
        return snackser.deletesnack(id);
    }
    @PutMapping("/update/{id}")
    public Snacks updatesnack(@PathVariable Long id,@RequestBody Snacks snacks){
        return snackser.updatesnack(id,snacks);

    }


}



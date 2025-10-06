package com.example.Test.Service;

import com.example.Test.Model.Snacks;
import com.example.Test.Repository.SnacksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SnacksService {

    @Autowired
    private SnacksRepository snackrepo;


    public List<Snacks> getsnack() {
        return snackrepo.findAll();
    }


    public Snacks addsnack(Snacks snacks) {
        return snackrepo.save(snacks);
    }


    public String deletesnack(Long id) {
        snackrepo.deleteById(id);
        return "delete successfully";
    }


    public Snacks updatesnack(Long id, Snacks snacks) {
        Optional<Snacks> s = snackrepo.findById(id);
        if (s.isPresent()){
            Snacks get = s.get();
            get.setName(snacks.getName());
            get.setDiscribtion(snacks.getDiscribtion());
            get.setPrice(snacks.getPrice());
            get.setExpirydate(snacks.getExpirydate());
            get.setQuantatity(snacks.getQuantatity());

            return snackrepo.save(get);
        }
        return null;
    }
}

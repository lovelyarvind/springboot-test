package com.example.Test.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Snacks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String discribtion;
    private Long price;
    private Long expirydate;
    private Long quantatity;

    public Snacks(){

    }

    public Snacks(Long id, String name, String discribtion, Long price, Long expirydate, Long quantatity) {
        this.id = id;
        this.name = name;
        this.discribtion = discribtion;
        this.price = price;
        this.expirydate = expirydate;
        this.quantatity = quantatity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDiscribtion() {
        return discribtion;
    }

    public void setDiscribtion(String discribtion) {
        this.discribtion = discribtion;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getExpirydate() {
        return expirydate;
    }

    public void setExpirydate(Long expirydate) {
        this.expirydate = expirydate;
    }

    public Long getQuantatity() {
        return quantatity;
    }

    public void setQuantatity(Long quantatity) {
        this.quantatity = quantatity;
    }
}

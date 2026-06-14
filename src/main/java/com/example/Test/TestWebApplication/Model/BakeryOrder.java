package com.example.Test.TestWebApplication.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;


@Entity
public class BakeryOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cakeName;
    private int quantity;
    private String status;

    @ManyToOne
    @JoinColumn(name = "chef_id")
    @JsonBackReference
    private Chef chef;


    public BakeryOrder() {
    }

    public BakeryOrder(Long id, String cakeName, int quantity, String status) {
        this.id = id;
        this.cakeName = cakeName;
        this.quantity = quantity;
        this.status = status;
    }

    public Chef getChef() {
        return chef;
    }

    public void setChef(Chef chef) {
        this.chef = chef;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCakeName() {
        return cakeName;
    }
    public void setCakeName(String cakeName) {
        this.cakeName = cakeName;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}

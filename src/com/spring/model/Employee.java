/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.spring.model;

/**
 *
 * @author Masud Rana
 */
public class Employee {
    private int id;
    private String name;

    public Employee() {
    }

    
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public void showEmployee(){
        System.out.println("Showing Employee");
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
}

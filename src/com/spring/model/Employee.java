package com.spring.model;

import java.util.List;


public class Employee {
    private int id;
    private String name;
    private Address addr;
    private List<Address> addrs;
    
    public Employee() {
    }
    
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    
    public Employee(int id, String name, Address addr) {
        this.id = id;
        this.name = name;
        this.addr = addr;
    }

    public Employee(int id, String name, Address addr, List<Address> addrs) {
        this.id = id;
        this.name = name;
        this.addr = addr;
        this.addrs = addrs;
    }
    
    
    
    public void showEmployee(){
        System.out.println(addr.toString());
        for (Address addr : addrs) {
            System.out.println(addr.toString());
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddr() {
        return addr;
    }

    public void setAddr(Address addr) {
        this.addr = addr;
    }
    
    
}

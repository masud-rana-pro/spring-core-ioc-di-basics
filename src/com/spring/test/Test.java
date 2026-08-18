package com.spring.test;

import com.spring.model.Address;
import com.spring.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        System.out.println("test");
        //Employee e = new Employee(0, "name");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Employee ee = (Employee) context.getBean("ee");
        ee.showEmployee();
        
//        Address addr = (Address) context.getBean("addr");
//        System.out.println(addr.toString());
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.spring.test;

import com.spring.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 *
 * @author Masud Rana
 */
public class Test {
    public static void main(String[] args) {
        System.out.println("Testing");
      ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
         Employee e1 = (Employee) context.getBean("e"); 
         e1.showEmployee();
         Employee e2 = (Employee) context.getBean("ee"); 
         e2.showEmployee();
         
         
    }

}

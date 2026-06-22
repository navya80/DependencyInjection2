package com.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = null;
       context = new ClassPathXmlApplicationContext("beans.xml");
       Employee obj = context.getBean(Employee.class, "emp");
       System.out.println(obj);
    }
}

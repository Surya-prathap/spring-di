package com.java.spring;

import com.java.spring.bean.Order;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Order order1 = context.getBean("order1", Order.class);
        System.out.println(order1);

        Order order2 = context.getBean("order2", Order.class);
        System.out.println(order2);
    }
}

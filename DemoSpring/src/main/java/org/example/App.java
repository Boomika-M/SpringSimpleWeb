package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Dev dev =context.getBean(Dev.class);
        //dev.setAge(20);
        //ystem.out.println(dev.getAge());
        dev.build();
    }
}

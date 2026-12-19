package org.example;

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
        ApplicationContext al=new ClassPathXmlApplicationContext("SpringBean.xml");
        Book b=(Book)al.getBean("Book1");
        Book b1=(Book)al.getBean("Book2");
        System.out.println(b);
        System.out.println(b1);
    }
}

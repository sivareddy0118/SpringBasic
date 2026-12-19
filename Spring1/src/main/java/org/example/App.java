package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext al=new ClassPathXmlApplicationContext("SpringBean.xml");
        Library lib =(Library)al.getBean("lib");
       List<Book> b= lib.getB();
       for (Book bs:b){
           System.out.println(bs);
       }
    }
}

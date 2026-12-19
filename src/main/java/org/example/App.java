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
        ApplicationContext ac=new ClassPathXmlApplicationContext("SpringBean.xml");
        Library lib=(Library) ac.getBean("lib");
        List<Book> b=lib.getB();
        for (Book s:b){
            System.out.println(s);
        }
    }
}

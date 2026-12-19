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
        ApplicationContext ctx=new ClassPathXmlApplicationContext("SpringBean.xml");
       Employeedao dao=(Employeedao) ctx.getBean("edao");
       int status=dao.saveEmp(new Employee("siva",50000,100));
       System.out.println(status);
    }
}

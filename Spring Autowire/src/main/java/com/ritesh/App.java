package com.ritesh;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Dev obj1 = context.getBean(Dev.class);
        obj1.build();

        ((ClassPathXmlApplicationContext) context).close();
    }
}

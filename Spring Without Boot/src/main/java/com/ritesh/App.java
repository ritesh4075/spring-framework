package com.ritesh;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Dev obj1 = (Dev)context.getBean("dev");
        // System.out.println(obj.getAge());
        // System.out.println(obj.getSalary());
        obj1.build();
        

// // Fetching the same bean again from Spring Container
// Laptop obj2 = (Laptop) context.getBean("laptop");

// // Checking the memory identity of the first bean object
// System.out.println(obj1.hashCode());

// // Checking the memory identity of the second bean object
// System.out.println(obj2.hashCode());

// // Verifying whether Spring returns the same object instance
// // Used to test Singleton Bean Scope (default scope in Spring)
// System.out.println(obj1 == obj2);

// // Calling method using first bean reference
// obj1.build();

// // Calling method using second bean reference
// obj2.compile();

// // Updating bean property using Setter Injection manually
// obj.setAge(18);

// // Verifying that the property value has been updated
// System.out.println(obj.getAge());

        
        ((ClassPathXmlApplicationContext) context).close();
    }
}

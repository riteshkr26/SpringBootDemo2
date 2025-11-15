package org.example;
import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Alien obj1 = context.getBean(Alien.class);
        System.out.println(obj1.getAge());
        obj1.code();

      /* Desktop dt = context.getBean("desktop",Desktop.class);
        dt.compile();

        Desktop dt1 = context.getBean("desktop",Desktop.class);
        dt1.compile();*/




      /*  // Spring container load ho raha hai aur spring.xml padh raha hai
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml"); // iske nichesab coommnet ho aur run kare toh ye scope prototype rahega toh usme ignore kar ke sirf singelton wala ko show karega
        // ✅ Yahan se alien1 bean milega jo XML me define hai
         Alien obj1 = (Alien) context.getBean("alien1");
        //obj1.setAge(21);
        System.out.println(obj1.getAge()); //Output: 21 (singleton scope by default)
        //System.out.println(obj1.getSalary());
        obj1.code();// this call to Laptop class by using spring.xml which provides reference attribute
        // Agar scope="singleton" hai → obj1 aur obj2 same object honge
        Alien obj2 = (Alien) context.getBean("alien1");
        System.out.println(obj1 == obj2);  // true (same object)
        */

       // Computer com=	context.getBean( Computer.class);

        // Agar scope="prototype" hota → obj1 aur obj2 alag-alag objects hote
        // System.out.println(obj1 == obj2);  // false (different objects)

       // Desktop obj=(Desktop)context.getBean("com2");
       // Desktop obj= context.getBean( Desktop.class);


        /* obj1.age=20;
        System.out.println(obj1.age);
         obj1.code();
       Alien obj2 = (Alien) context.getBean("alien1");
       System.out.println(obj2.age);
        obj2.code();
        System.out.println( "Hello World!" );*/
    }
}

package org.example.Notes;

public class Spring2Notes {



    /*
======================================================
     🌱 SPRING BOOT: JAVA-BASED CONFIGURATION NOTES
======================================================

1. @Configuration + @ComponentScan
   - @Configuration → marks AppConfig as a config class.
   - @ComponentScan("org.example") → auto-detects @Component classes.
   - Use: Replace XML config with pure Java code.

2. @Bean Method
   - Defines bean manually in Java class.
   - Example: @Bean public Alien alien() { return new Alien(); }
   - Bean name = method name (can override with @Bean(name="x")).

3. Bean Name
   - Default → method name (e.g. alien(), desktop()).
   - Custom → @Bean(name={"alias1","alias2"}).

4. Scope Annotation
   - Default → singleton (one object per container).
   - @Scope("prototype") → new object every time.
   - Use: Choose between shared or new objects.

5. @Autowired
   - Spring auto-injects dependency.
   - Can be used on field, setter, or constructor.
   - Field injection → directly on property.
   - Setter injection → on setter method.
   - Constructor injection → on constructor.

6. @Primary and @Qualifier
   - @Primary → default bean if multiple same-type beans exist.
   - @Qualifier("beanName") → choose exact bean to inject.
   - Use: Resolve conflicts in dependency injection.

7. Component Stereotype Annotations
   - @Component → generic Spring-managed class.
   - @Service → business logic class.
   - @Repository → DAO (data access) class.
   - @Controller / @RestController → web layer.
   - Use: Auto-detect and register beans via scanning.

8. @Value Annotation
   - Injects literal values into fields.
   - Example: @Value("21") private int age;

------------------------------------------------------
✨ USES / ADVANTAGES
- No XML → pure Java-based configuration.
- Cleaner and type-safe.
- Easy testing and refactoring.
- Fine-grained control with @Bean + auto-detection.

🔥 COMMON INTERVIEW QUESTIONS + SHORT ANSWERS

Q1. Difference between XML config and Java-based config?
    - XML uses <bean> tags; Java config uses @Configuration + @Bean.
    - Java config is type-safe and easier to refactor.

Q2. What is the default bean scope in Spring?
    - Singleton (only one object per Spring container).

Q3. When to use @Primary vs @Qualifier?
    - @Primary → make one bean default.
    - @Qualifier → explicitly choose one when multiple beans exist.

Q4. Types of Autowiring in annotations?
    - Field, Constructor, Setter injection.

Q5. Difference between @Component and @Bean?
    - @Component → class-level, auto-scanned.
    - @Bean → method-level, manual bean definition.

Q6. Why use @Value?
    - To inject constants or values from properties into fields.

Q7. Advantage of Java-based config?
    - Type-safe, no XML, IDE support, reusable.

======================================================
*/

}

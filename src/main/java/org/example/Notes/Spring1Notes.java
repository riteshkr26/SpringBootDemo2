package org.example.Notes;

public class Spring1Notes {


    /*
======================================================
        🌱 SPRING BEANS & DEPENDENCY INJECTION NOTES
======================================================

1. Spring Bean XML
   - Beans are defined in XML using <bean>.
   - Use: Configure objects outside Java code.

2. Object Creation
   - IoC container creates/manages objects.
   - Advantage: No "new" keyword, central control.

3. Setter Injection
   - Use <property> to inject values via setter.
   - Advantage: Flexible, can change values easily.

4. ref Attribute
   - Links another bean by id.
   - Use: To reuse objects across beans.

5. Constructor Injection
   - Use <constructor-arg> to inject values.
   - Advantage: Ensures required values at creation.

6. Creating Interface
   - Define interface + multiple implementations.
   - Advantage: Loose coupling, easy to extend.

7. Autowiring
   - byName → Match property name with bean id.
   - byType → Match property type with bean class.
   - Advantage: Reduces manual wiring.

8. Primary Bean
   - primary="true" → default bean if multiple exist.
   - Use: Avoids "NoUniqueBeanDefinitionException".

9. Lazy Init
   - lazy-init="true" → Bean created only when needed.
   - Advantage: Saves memory, faster startup.

10. Inner Bean
    - Define a bean inside another bean’s <property>.
    - Use: For small, private helper objects.

11. Get Bean by Type
    - context.getBean(Laptop.class) → fetch by type.
    - Use: Cleaner than always using ids.

------------------------------------------------------
✨ Overall Purpose:
   - Loose coupling
   - Easy configuration
   - Reuse of components
   - Flexible and testable design

🔥 Common Interview Questions & Answers:

Q1. Difference between Setter & Constructor Injection?
    - Setter → Optional dependencies, flexible, can change later.
    - Constructor → Mandatory dependencies, ensures all values at object creation.

Q2. What is Autowiring and its types?
    - Autowiring automatically injects dependencies.
    - Types: byName (match property name with bean id),
             byType (match property type with bean class).

Q3. When to use Primary Bean?
    - When multiple beans of same type exist → mark one as primary
      so Spring knows which one to inject by default.

Q4. Why use Lazy Init?
    - To save memory and improve startup time → bean is created only
      when actually needed.

Q5. Difference between ref attribute and Inner Bean?
    - ref → Injects an already defined bean by its id (shared bean).
    - Inner Bean → Define a bean inside another bean’s property (private bean, not reusable).

======================================================
*/

}

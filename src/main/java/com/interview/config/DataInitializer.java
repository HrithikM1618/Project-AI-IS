package com.interview.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.interview.model.Question;
import com.interview.model.User;
import com.interview.repository.QuestionRepository;
import com.interview.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(QuestionRepository questionRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            // Add sample questions if database is empty
            if (questionRepository.count() == 0) {
                // Java
                Question q1 = new Question();
                q1.setQuestion("What is Object-Oriented Programming?");
                q1.setKeywords("encapsulation,inheritance,polymorphism,abstraction,classes,objects");
                q1.setCategory("Java");
                questionRepository.save(q1);

                Question q3 = new Question();
                q3.setQuestion("What is the difference between ArrayList and LinkedList in Java?");
                q3.setKeywords("ArrayList,LinkedList,array,performance,insertion,deletion,random access");
                q3.setCategory("Java");
                questionRepository.save(q3);

                // Spring
                Question q4 = new Question();
                q4.setQuestion("What is Dependency Injection in Spring?");
                q4.setKeywords("Spring,DI,Inversion of Control,IoC,beans,autowired");
                q4.setCategory("Spring");
                questionRepository.save(q4);

                // Python
                Question q5 = new Question();
                q5.setQuestion("What are Python Decorators?");
                q5.setKeywords("decorator,function,wrapper,meta programming,arguments");
                q5.setCategory("Python");
                questionRepository.save(q5);

                Question q6 = new Question();
                q6.setQuestion("Explain the Global Interpreter Lock (GIL) in Python.");
                q6.setKeywords("GIL,threading,interpreter,concurrency,multiprocessing,lock");
                q6.setCategory("Python");
                questionRepository.save(q6);

                // JavaScript
                Question q7 = new Question();
                q7.setQuestion("What is a Closure in JavaScript?");
                q7.setKeywords("closure,scope,lexical,function,inner function,private variables");
                q7.setCategory("JavaScript");
                questionRepository.save(q7);

                Question q8 = new Question();
                q8.setQuestion("Explain the Event Loop in JavaScript.");
                q8.setKeywords("event loop,call stack,callback queue,microtasks,asynchronous,single-threaded");
                q8.setCategory("JavaScript");
                questionRepository.save(q8);

                // C++
                Question q9 = new Question();
                q9.setQuestion("What is the difference between Pointers and References in C++?");
                q9.setKeywords("pointer,reference,memory address,null,reseat,dereferencing");
                q9.setCategory("C++");
                questionRepository.save(q9);

                // SQL
                Question q10 = new Question();
                q10.setQuestion("Difference between INNER JOIN and LEFT JOIN in SQL.");
                q10.setKeywords("JOIN,INNER,LEFT,NULL,records,matching,tables");
                q10.setCategory("SQL");
                questionRepository.save(q10);

                // Web Development
                Question q2 = new Question();
                q2.setQuestion("Explain the concept of RESTful APIs");
                q2.setKeywords("REST,HTTP,GET,POST,PUT,DELETE,stateless,resources,JSON");
                q2.setCategory("Web Development");
                questionRepository.save(q2);

                System.out.println("Sample questions initialized with extensive categories!");
            }

            // Add sample user if database is empty
            if (userRepository.count() == 0) {
                User user = new User();
                user.setUsername("demo");
                user.setEmail("demo@example.com");
                user.setPassword(passwordEncoder.encode("password"));
                userRepository.save(user);

                System.out.println("Sample user created - Username: demo, Password: password");
            }
        };
    }
}

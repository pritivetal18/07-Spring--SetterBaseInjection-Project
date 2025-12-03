package com.cjc.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cjc.model.Student;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext context= new ClassPathXmlApplicationContext("bean.xml");
        Student st=context.getBean("s",Student.class);
        System.out.println(st.getRollno());
        System.out.println(st.getName());
        System.out.println(st.getAge());
        System.out.println(st.getMark());
        
        System.out.println("*************************");
        
        Student st1=context.getBean("s1",Student.class);
        System.out.println(st1.getRollno());
        System.out.println(st1.getName());
        System.out.println(st1.getAge());
        System.out.println(st1.getMark());
	}
	}



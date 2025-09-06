package com;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext ioc = new ClassPathXmlApplicationContext("config.xml");
		 
		
	BeanFactory bf = new XmlBeanFactory(new ClassPathResource("config.xml"));
    Person p = (Person) bf.getBean("myPerson", Person.class); 
		 
	}
}

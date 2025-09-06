package com;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages="com")
public class StudentConfiguration {

	@Bean
	public EntityManager getEntityManager() {
		return Persistence.createEntityManagerFactory("postgres").createEntityManager();
	}
	
//	@Bean
//	public InternalResourceViewResolver getInternalResourceViewResolver() {
//		InternalResourceViewResolver view=new InternalResourceViewResolver();
//		view.setPrefix("/WEB-INF/display/");
//		view.setSuffix(".jsp");
//		return view;
//	}

}

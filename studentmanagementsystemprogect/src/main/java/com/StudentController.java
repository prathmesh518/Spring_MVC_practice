package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StudentController {

	@Autowired
	EntityManager em; 
	
	
	@RequestMapping("/a")
	public String getlogin() {
		return "login.jsp";
	}
	
	@PostMapping("/b")
	//@requestParam is used for when we have to take single property
	public String getRegister(@RequestParam("name") String name,@RequestParam("email") String email) {
		System.out.println(name);
		System.out.println(email);
		return "sucssfull.jsp";
	}
	@PostMapping("/create")
	//we use @ModelAttribute for adding object 
	public String getCreateStudent(@ModelAttribute Student s) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(s);
		et.commit();
		System.out.println(s.getId());
		System.out.println(s.getName());
		System.out.println(s.getEmail());
		return "sucssfull.jsp";
		}
	@GetMapping("/get")
	public ModelAndView get() {
		ModelAndView mav = new ModelAndView("view.jsp");
//		String res="hello";
//		mav.addObject("a",res);
//		return mav;
		
//		if i have to add list of data
//		List<String> li=new ArrayList();
//		li.add("hi");
//		li.add("hello");
//		li.add("good nigth");
//		li.add("bye");
//		mav.addObject("a", li);
//		return mav;
		
		
//		to fetch the data from database
		
		String jpql="select s from Student s";
		Query query = em.createQuery(jpql);
		List<Student> li = query.getResultList();
		mav.addObject("student",li);
		return mav;
		
	}
	
	
//	to delete by id 
	@RequestMapping("/delete")
	public ModelAndView delete(@RequestParam  int id) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		Student s = em.find(Student.class, id);
		em.remove(s);
		et.commit();
		return get();
	}
	
	
//	search by id
	@RequestMapping("/search")
	public ModelAndView searchId(@RequestParam int id) {
		ModelAndView mav=new ModelAndView("viewsearch.jsp");
		EntityTransaction et = em.getTransaction();
		et.begin();
		Student s = em.find(Student.class, id);
		mav.addObject("student",s);
		et.commit();
		 return mav;
		 
	
	}
	
	
}

package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutowiredAnnotationDemo 
{

 public static void main(String[] args) 
 {
  @SuppressWarnings("resource")
  ApplicationContext context=new ClassPathXmlApplicationContext("beanconfig.xml");
  Student student=context.getBean(Student.class);
  student.display();

 }

}
package com.spring.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.model.Car;
import com.spring.model.Engine;
import com.spring.model.Gear;

public class DriverApp {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext iocContainer = new ClassPathXmlApplicationContext("resources/mybeansconfig.xml");
		
		Engine eng1=(Engine)iocContainer.getBean("e1");
		System.out.println(eng1);
		
		Engine eng2=(Engine)iocContainer.getBean("e2");
		System.out.println(eng2);
		
		Gear gear1=(Gear)iocContainer.getBean("g1");
		System.out.println(gear1);
		
		Gear gear2=(Gear)iocContainer.getBean("g2");
		System.out.println(gear2);
		
		Car car1=iocContainer.getBean("c1", Car.class);
		System.out.println(car1);
		
		Car car2=iocContainer.getBean("c2", Car.class);
		System.out.println(car2);
		
		System.out.println(car1==car2);
	}
}

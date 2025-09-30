package com.nt;

import java.time.LocalDate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import com.nt.sbeans.SeasonFinder;

@SpringBootApplication
public class BootIocProj01DependencyInjectionApplication {
	@Bean(name="ldate")
	public LocalDate createDate() {
		System.out.println("BootIocProj01DependencyInjectionApplication.createDate()");
		return LocalDate.now();
	}

	public static void main(String[] args) {
		
		
		//create IOC container
		try(ConfigurableApplicationContext ctx=
		SpringApplication.run(BootIocProj01DependencyInjectionApplication.class, args);){
			//get spring bean class object ref
			SeasonFinder finder=ctx.getBean("sf",SeasonFinder.class);
			
			String msg=finder.showSeasonName();
			System.out.println("Season name::"+msg); 
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}

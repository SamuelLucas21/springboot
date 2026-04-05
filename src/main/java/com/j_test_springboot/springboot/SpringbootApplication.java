package com.j_test_springboot.springboot;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.RestController;

import com.j_test_springboot.springboot.model.UserEntity;
import com.j_test_springboot.springboot.services.APIUsers;

@RestController
@SpringBootApplication
public class SpringbootApplication {

	@Autowired
	private List_Users users_List_Users;

	@Autowired
	private APIUsers users;

	@Bean
	public CommandLineRunner runner(){

		return args ->{
			users.save_user(UserEntity.builder()
							.email("samuel@gmail.com")
							.name("Samuel").id(0).build());
		
			for( var i : users_List_Users.getList_user()
			.values()
			.stream()
			.collect(Collectors.toList())){
				System.out.println(i.getName());
			}

		};
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringbootApplication.class, args);
	}

}

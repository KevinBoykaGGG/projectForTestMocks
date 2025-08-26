package com.projectForTestMocks;

import com.projectForTestMocks.persistence.repository.PlayerRepositoryImpl;
import com.projectForTestMocks.service.PlayerServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MockitoApplication {

	public static void main(String[] args) {
		PlayerRepositoryImpl playerRepository = new PlayerRepositoryImpl();
		PlayerServiceImpl playerService = new PlayerServiceImpl(playerRepository);

		//System.out.println(playerService.findAll());
		//System.out.println(playerService.findById(1L));
		//playerService.deleteById(1L);
		//System.out.println(playerService.findAll());
	}

}

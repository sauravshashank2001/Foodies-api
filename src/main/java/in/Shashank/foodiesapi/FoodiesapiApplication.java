package in.Shashank.foodiesapi;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.Arrays;

@SpringBootApplication
public class FoodiesapiApplication {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Autowired
	private Environment environment;
	public static void main(String[] args) {
		SpringApplication.run(FoodiesapiApplication.class, args);
	}
	@PostConstruct
	public void logDb() {
		System.out.println("Mongo DB name: " + mongoTemplate.getDb().getName());
	}

	@PostConstruct
	public void logProfile() {
		System.out.println("Active profiles: " + Arrays.toString(environment.getActiveProfiles()));
	}
}

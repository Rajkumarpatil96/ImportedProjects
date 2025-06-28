package rajesh.kumar.HBP.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import rajesh.kumar.HBP.entity.Country;

@RestController
public class Country2Controller {

	@Bean
	public RestTemplate getRestTemplate1() {
		return new RestTemplate();
	}

	@Autowired
	private RestTemplate restTemplate;

	static final String Country_URL_MS = "http://localhost:8081/";

	@GetMapping("/get/{con}")
	public String fetchCountry(@PathVariable int con) {
		
		Country country = restTemplate.exchange(Country_URL_MS + "whole/" + con, HttpMethod.GET, null, Country.class).getBody();
				
		System.out.println("Country from Country Report Project :" + country);
		return restTemplate.getForObject(Country_URL_MS + "whole/" + con, String.class);

	}

	@GetMapping("/get")
	public String fetchCountry() {
		return restTemplate.exchange(Country_URL_MS + "whole", HttpMethod.GET, null, String.class).getBody();
	}


	@PostMapping("/addCountry")
	public String addCountry(@RequestBody Country country) {
		return restTemplate.postForObject(Country_URL_MS + "addCountry", country, String.class);
	}

}

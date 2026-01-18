package io.github.variancelab.football.data;

import io.github.variancelab.football.data.client.ScrapingClient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@Slf4j
@AllArgsConstructor
@SpringBootApplication
@ConfigurationPropertiesScan
public class FootballDataServiceApplication implements CommandLineRunner {

	private ScrapingClient scrapingClient;

	static void main(String[] args) {
		SpringApplication.run(FootballDataServiceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		String s = scrapingClient.fetchHtml("url-here");
		log.info(s);
	}

}

package com.finmkt.searchapplication

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.finmkt.searchapplication.Repo.mongo")
@EnableElasticsearchRepositories(basePackages = "com.finmkt.searchapplication.Repo.elastic")
class SearchapplicationApplication {

	static void main(String[] args) {
		SpringApplication.run(SearchapplicationApplication, args)
	}

}

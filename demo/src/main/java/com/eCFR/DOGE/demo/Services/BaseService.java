package com.eCFR.DOGE.demo.Services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.client.RestTemplate;

public class BaseService<T extends JpaRepository> {
    protected RestTemplate restTemplate = new RestTemplate();
    protected T repository;
    protected String baseUrl = "https://www.ecfr.gov/api";

    public BaseService(T repository) {
        this.repository = repository;
    }

}

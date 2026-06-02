package com.haneen.moviecatalogservice.services;

import com.haneen.moviecatalogservice.models.Rating;
import com.haneen.moviecatalogservice.models.UserRating;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Service
public class UserRatingInfo {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "movieCatalog", fallbackMethod = "getFallbackUserRating")
    public UserRating getUserRating(String userId){
        return restTemplate.getForObject("http://ratings-data-service/ratingsdata/user/" + userId, UserRating.class);
    }

    public UserRating getFallbackUserRating(String userId, Exception ex){
        System.out.println("RATING FALLBACK");
        System.out.println(ex.getClass());
        UserRating userRating = new UserRating();
        userRating.setUserId(userId);
        userRating.setRatings(Arrays.asList(
                new Rating("0",0)
        ));
        return userRating;
    }
}

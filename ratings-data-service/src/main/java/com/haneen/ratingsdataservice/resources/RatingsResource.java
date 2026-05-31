package com.haneen.ratingsdataservice.resources;

import com.haneen.ratingsdataservice.models.Rating;
import com.haneen.ratingsdataservice.models.UserRating;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/ratingsdata")
public class RatingsResource {

    @GetMapping("movies/{movieId}")
    public Rating getRating(@PathVariable String movieId){

        return new Rating(movieId,4);
    }

    @GetMapping("/user/{userId}")
    public UserRating getUserRating(@PathVariable String userId){
        UserRating userRating = new UserRating();
        userRating.initData(userId);
        return userRating;
    }
}

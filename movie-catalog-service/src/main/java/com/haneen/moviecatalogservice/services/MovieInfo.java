package com.haneen.moviecatalogservice.services;

import com.haneen.moviecatalogservice.models.CatalogItem;
import com.haneen.moviecatalogservice.models.Movie;
import com.haneen.moviecatalogservice.models.Rating;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MovieInfo {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "movieCatalog", fallbackMethod = "getFallbackCatalogItem")
    public CatalogItem getCatalogItem(Rating rating){
        Movie movie = restTemplate.getForObject("http://movie-info-service/movies/" + rating.getMovieId(), Movie.class);
        return new CatalogItem(movie.getName(), movie.getDescription(), rating.getRating());
    }

    public CatalogItem getFallbackCatalogItem(Rating rating, Exception ex){
        System.out.println("MOVIE FALLBACK");
        System.out.println(ex.getClass());
        return new CatalogItem("movie name is not found", "", rating.getRating());
    }

}

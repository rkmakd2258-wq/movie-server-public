package com.rkmakd2258.movie_server.controller;

import com.rkmakd2258.movie_server.dto.MovieCountResponse;
import com.rkmakd2258.movie_server.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {

    MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }


    @GetMapping("/api/v1/movie/{movieId}")
      getMovie(@PathVariable Integer movieId){
        = movieService.getMovie(movieId);
    }

    @GetMapping("/api/v1/boxOffice")
    public ResponseEntity<MovieCountResponse> getBoxOffice(@RequestParam String date){
        MovieCountResponse response = movieService.getBoxOffice(date);
        return ResponseEntity.status(200).body(response);
    }

}
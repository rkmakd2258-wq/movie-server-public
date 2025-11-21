package com.rkmakd2258.movie_server.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class MovieCountResponse {
    public int movieCount;
    public List<Movie> movieList;
}
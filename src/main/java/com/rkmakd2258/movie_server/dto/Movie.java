package com.rkmakd2258.movie_server.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    public int movieId;
    public String title;
    public String openDate;
    public int count;
    public long salesAmount;
}
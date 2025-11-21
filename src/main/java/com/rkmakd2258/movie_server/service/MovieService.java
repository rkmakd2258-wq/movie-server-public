package com.rkmakd2258.movie_server.service;

import com.rkmakd2258.movie_server.dto.BoxOfficeResponse;
import com.rkmakd2258.movie_server.dto.Movie;
import com.rkmakd2258.movie_server.dto.MovieCountResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;

@Service
public class MovieService {

    final String boxOfficeUrl = "http://www.kobis.or.kr/kobisopenapi/webservice/rest/boxoffice/searchDailyBoxOfficeList.json";
    final String movieDetailUrl = "http://www.kobis.or.kr/kobisopenapi/webservice/rest/movie/searchMovieInfo.json";
    @Value("${movie.api.key}")
    String key;

    WebClient movieWebClient;

    public MovieService(WebClient movieWebClient) {
        this.movieWebClient = movieWebClient;
    }

    public MovieCountResponse getBoxOffice(String date) {

        URI uri = UriComponentsBuilder
                .fromUriString(boxOfficeUrl)
                .queryParam("key", key)
                .queryParam("targetDt", date)
                .build()
                .encode()
                .toUri();

        BoxOfficeResponse movieResponse = movieWebClient.get().uri(uri).retrieve().bodyToMono(BoxOfficeResponse.class).block();

        // 위에서 받은 영진원 데이터를,
        // 우리 API에 맞게, 데이터를 가공해서, 보내준다.
        MovieCountResponse response = new MovieCountResponse();
        response.movieCount = movieResponse.boxOfficeResult.dailyBoxOfficeList.size();

        ArrayList<Movie> movieArrayList = new ArrayList<>();
        for( BoxOfficeResponse.DailyBoxOffice dailyBoxOffice : movieResponse.boxOfficeResult.dailyBoxOfficeList ){
            Movie movie = new Movie();
            movie.movieId = Integer.parseInt(dailyBoxOffice.movieCd);
            movie.title = dailyBoxOffice.movieNm;
            movie.openDate = dailyBoxOffice.openDt;
            movie.count = Integer.parseInt( dailyBoxOffice.audiCnt ) ;
            movie.salesAmount = Long.parseLong(dailyBoxOffice.salesAmt);
            movieArrayList.add(movie);
        }

        response.movieList = movieArrayList;
        return response;
    }

    public  getMovie(Integer movieId) {
        URI uri = UriComponentsBuilder.fromUriString(movieDetailUrl).queryParam("key", key).queryParam("movieCd", movieId).build().encode().toUri();

        Mo = movieWebClient.get().uri(uri).retrieve().bodyToMono(MovieInfoResult.class).block();
    }
}
package io.javabrains.movie_info_service.Resource;

import io.javabrains.movie_info_service.models.movie;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MovieResource {
    @RequestMapping("/{movieId}")

    public movie getinfo(@PathVariable("movieId")String movieId){
        return new movie(movieId, "Test name");

    }
}

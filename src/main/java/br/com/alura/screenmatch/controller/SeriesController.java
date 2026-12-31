package br.com.alura.screenmatch.controller;

import br.com.alura.screenmatch.dto.DtoEpisodes;
import br.com.alura.screenmatch.dto.DtoSeries;
import br.com.alura.screenmatch.service.SeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/series")
public class SeriesController {

    @Autowired
    SeriesService service;

    @GetMapping()
    public List<DtoSeries> getSeries() {
        return service.getAllSeries();
    }

    @GetMapping("/top5")
    public List<DtoSeries> getTop5Series() {
        return service.getTop5Series();
    }

    @GetMapping("/releases")
    public List<DtoSeries> getReleases() {
        return service.getReleases();
    }

    @GetMapping("/{id}")
    public DtoSeries getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/{id}/seasons/all")
    public List<DtoEpisodes> getAllSeasons(@PathVariable Long id) {
        return service.getAllSeasons(id);
    }

}

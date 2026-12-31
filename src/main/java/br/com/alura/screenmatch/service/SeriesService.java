package br.com.alura.screenmatch.service;

import br.com.alura.screenmatch.dto.DtoEpisodes;
import br.com.alura.screenmatch.dto.DtoSeries;
import br.com.alura.screenmatch.model.Series;
import br.com.alura.screenmatch.repository.SeriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SeriesService {
    @Autowired
    private SeriesRepository repository;

    public List<DtoSeries> getAllSeries() {
        return convertData(repository.findAll());
    }

    public List<DtoSeries> getTop5Series() {
        return convertData(repository.findTop5ByOrderByRatingDesc());
    }

    private List<DtoSeries> convertData(List<Series> series) {
        return series
                .stream()
                .map(s -> new DtoSeries(s.getId(), s.getTitle(), s.getTotalSeasons(), s.getRating(), s.getGenre(), s.getActors(), s.getPoster(), s.getPlot()))
                .collect(Collectors.toList());
    }

    public List<DtoSeries> getReleases() {
        return convertData(repository.lastReleases());
    }

    public DtoSeries getById(Long id) {
        Optional<Series> series = repository.findById(id);

        if (series.isPresent()) {
            Series s = series.get();
            return new DtoSeries(s.getId(), s.getTitle(), s.getTotalSeasons(), s.getRating(), s.getGenre(), s.getActors(), s.getPoster(), s.getPlot());
        }
        return null;
    }

    public List<DtoEpisodes> getAllSeasons(Long id) {
        Optional<Series> series = repository.findById(id);

        if (series.isPresent()) {
            Series s = series.get();
            return s.getEpisodes().stream()
                    .map(e -> new DtoEpisodes(e.getSeason(), e.getNumber(), e.getTitle()))
                    .collect(Collectors.toList());
        }
        return null;
    }
}

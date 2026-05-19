package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Movie;
import nextoo.academy.mymovies.model.MovieCollection;
import nextoo.academy.mymovies.model.Production;


public class MovieMapper {
    private MovieMapper() {
    }

    private static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/";

    public static Movie toModel(MovieDTO dto) {
        return new Movie(dto.id(),
                dto.title(),
                dto.tagline(),
                dto.overview(),
                IMAGE_BASE_URL + dto.posterPath(),
                IMAGE_BASE_URL + dto.backdropPath(),
                collectionToModel(dto.movieCollections()),
                dto.budget(),
                dto.revenue(),
                GenresMapper.listToModel(dto.genres()),
                dto.homepage(),
                dto.language(),
                dto.popularity(),
                dto.producers().stream().map(MovieMapper::productionToModel).toList(),
                dto.released(),
                KeyWordMapper.listToModel(dto.keywords().get("keywords")),
                PersonMapper.listToModel(dto.cast().get("cast")),
                dto.adultOnly());
    }

    public static MovieCollection collectionToModel(MovieCollectionDTO dto) {
        if (dto == null) {
            return null;
        }
        return new MovieCollection(dto.id(),
                dto.name(),
                IMAGE_BASE_URL + dto.posterPath(),
                IMAGE_BASE_URL + dto.backdropPath());
    }

    public static Production productionToModel(ProductionDTO dto) {
        return new Production(
                dto.id(),
                IMAGE_BASE_URL + dto.logoPath(),
                dto.name(),
                dto.country()
        );
    }
}

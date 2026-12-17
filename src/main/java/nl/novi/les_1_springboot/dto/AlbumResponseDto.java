package nl.novi.les_1_springboot.dto;

import nl.novi.les_1_springboot.entities.GenreEntity;
import nl.novi.les_1_springboot.entities.PublisherEntity;
import nl.novi.les_1_springboot.repositories.PublisherRepository;

public class AlbumResponseDto {

    private Long id;
    private String title;
    private int releaseYear;
    private GenreResponseDto genre;

    public PublisherResponseDto getPublisher() {
        return publisher;
    }

    public void setPublisher(PublisherResponseDto publisher) {
        this.publisher = publisher;
    }

    public GenreResponseDto getGenre() {
        return genre;
    }

    public void setGenre(GenreResponseDto genre) {
        this.genre = genre;
    }

    private PublisherResponseDto publisher;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
}

package nl.novi.les_1_springboot.mappers;

import nl.novi.les_1_springboot.dto.AlbumRequestDto;
import nl.novi.les_1_springboot.dto.AlbumResponseDto;
import nl.novi.les_1_springboot.entities.AlbumEntity;
import nl.novi.les_1_springboot.entities.GenreEntity;
import nl.novi.les_1_springboot.entities.PublisherEntity;
import nl.novi.les_1_springboot.exception.ResourceNotFoundException;
import nl.novi.les_1_springboot.repositories.GenreRepository;
import nl.novi.les_1_springboot.repositories.PublisherRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Primary
@Component
public class AlbumMapper {

    private final GenreRepository genreRepository;
    private final PublisherRepository publisherRepository;
    protected final GenreMapper genreMapper;
    protected final PublisherMapper publisherMapper;

    public AlbumMapper(GenreRepository genreRepository, PublisherRepository publisherRepository, GenreMapper genreMapper, PublisherMapper publisherMapper) {
        this.genreRepository = genreRepository;
        this.publisherRepository = publisherRepository;
        this.genreMapper = genreMapper;
        this.publisherMapper = publisherMapper;
    }

    public AlbumEntity toEntity(AlbumRequestDto albumDto){
        AlbumEntity albumEntity = new AlbumEntity();

        albumEntity.setTitle(albumDto.getTitle());
        albumEntity.setReleaseYear(albumDto.getReleaseYear());

        return  albumEntity;
    }

    public AlbumResponseDto toDto(AlbumEntity albumEntity){
        AlbumResponseDto albumDto = new AlbumResponseDto();

        albumDto.setReleaseYear(albumEntity.getReleaseYear());
        albumDto.setId(albumEntity.getId());
        albumDto.setTitle(albumEntity.getTitle());

        if(albumDto.getGenre() != null) {
            albumDto.setGenre(genreMapper.toDto(albumEntity.getGenre()));
        }
        if(albumDto.getPublisher() != null) {
            albumDto.setPublisher(publisherMapper.toDto(albumEntity.getPublisher()));
        }

        return albumDto;
    }

}

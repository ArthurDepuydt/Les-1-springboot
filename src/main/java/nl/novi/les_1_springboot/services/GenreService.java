package nl.novi.les_1_springboot.services;

import nl.novi.les_1_springboot.dto.GenreRequestDto;
import nl.novi.les_1_springboot.dto.GenreResponseDto;
import nl.novi.les_1_springboot.entities.AlbumEntity;
import nl.novi.les_1_springboot.entities.GenreEntity;
import nl.novi.les_1_springboot.exception.ResourceNotFoundException;
import nl.novi.les_1_springboot.mappers.GenreMapper;
import nl.novi.les_1_springboot.repositories.AlbumRepository;
import nl.novi.les_1_springboot.repositories.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class GenreService {

    public final GenreRepository genreRepository;
    public final AlbumRepository albumRepository;
    public final GenreMapper genreMapper;

    public GenreService(GenreRepository genreRepository, AlbumRepository albumRepository, GenreMapper genreMapper) {
        this.genreRepository = genreRepository;
        this.albumRepository = albumRepository;
        this.genreMapper = genreMapper;
    }

    public GenreResponseDto getGenreById(Long id) {
        GenreEntity genre = genreRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Genre " + id + " not found"));

        return genreMapper.toDto(genre);
    }

    public List<GenreResponseDto> getAllGenres(){
        List<GenreEntity> courses = this.genreRepository.findAll();

        return courses
                .stream()
                .map(genreMapper::toDto)
                .toList();
    }

    public GenreResponseDto createGenre(GenreRequestDto genreInput){
        GenreEntity genre = genreMapper.toEntity(genreInput);

        return genreMapper.toDto(genreRepository.save(genre));
    }

    public GenreResponseDto updateGenre(Long id, GenreRequestDto input){
        GenreEntity genre = genreRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Genre " + id + " not found"));

        genre.setName(input.getName());
        genre.setDescription(input.getDescription());

        genreRepository.save(genre);

        return genreMapper.toDto(genre);
    }

    public void deleteGenre(Long id){
        Optional<GenreEntity> optionalGenre = genreRepository.findById(id);
        if (optionalGenre.isPresent()){
            List<AlbumEntity> albumsToDelete = albumRepository.findByGenre_Id(id);
            for(AlbumEntity album : albumsToDelete){
                album.setGenre(null);
                albumRepository.save(album);
            }
            genreRepository.deleteById(id);
        }
    }
}

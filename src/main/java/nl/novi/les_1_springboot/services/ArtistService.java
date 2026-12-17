package nl.novi.les_1_springboot.services;

import nl.novi.les_1_springboot.dto.ArtistRequestDto;
import nl.novi.les_1_springboot.dto.ArtistResponseDto;
import nl.novi.les_1_springboot.entities.AlbumEntity;
import nl.novi.les_1_springboot.entities.ArtistEntity;
import nl.novi.les_1_springboot.exception.ResourceNotFoundException;
import nl.novi.les_1_springboot.mappers.ArtistMapper;
import nl.novi.les_1_springboot.repositories.AlbumRepository;
import nl.novi.les_1_springboot.repositories.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistService {

    public final ArtistRepository artistRepository;
    public final AlbumRepository albumRepository;
    public final ArtistMapper artistMapper;

    public ArtistService(ArtistRepository artistRepository, AlbumRepository albumRepository, ArtistMapper artistMapper) {
        this.artistRepository = artistRepository;
        this.albumRepository = albumRepository;
        this.artistMapper = artistMapper;
    }

    public ArtistResponseDto getArtistById(Long id) {
        ArtistEntity artist = artistRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Artist " + id + " not found"));

        return artistMapper.toDto(artist);
    }

    public List<ArtistResponseDto> getAllArtists(){
        List<ArtistEntity> courses = this.artistRepository.findAll();

        return courses
                .stream()
                .map(artistMapper::toDto)
                .toList();
    }

    public ArtistResponseDto createArtist(ArtistRequestDto artistInput){
        ArtistEntity artist = artistMapper.toEntity(artistInput);

        return artistMapper.toDto(artistRepository.save(artist));
    }

    public ArtistResponseDto updateArtist(Long id, ArtistRequestDto input){
        ArtistEntity artist = artistRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Artist " + id + " not found"));

        artist.setName(input.getName());
        artist.setBiography(input.getBiography());

        artistRepository.save(artist);

        return artistMapper.toDto(artist);
    }

    public void deleteArtist(Long id){
        Optional<ArtistEntity> optionalArtist = artistRepository.findById(id);
        if (optionalArtist.isPresent()){
            artistRepository.deleteById(id);
        }
    }

    public List<ArtistResponseDto> getArtistsForAlbum(Long id) {
        AlbumEntity album = albumRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Album " + id + " not found"));

        List<ArtistEntity> artists = artistRepository.findArtistsByAlbumsId(id);
        List<ArtistResponseDto> artistsDto = new ArrayList<>();

        for (ArtistEntity artist : artists){
            artistsDto.add(artistMapper.toDto(artist));
        }

        return artistsDto;
    }
}

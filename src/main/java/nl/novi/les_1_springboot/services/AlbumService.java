package nl.novi.les_1_springboot.services;

import nl.novi.les_1_springboot.dto.AlbumExtendedResponseDto;
import nl.novi.les_1_springboot.dto.AlbumRequestDto;
import nl.novi.les_1_springboot.dto.AlbumResponseDto;
import nl.novi.les_1_springboot.entities.*;
import nl.novi.les_1_springboot.exception.ResourceNotFoundException;
import nl.novi.les_1_springboot.mappers.AlbumExtendedDTOMapper;
import nl.novi.les_1_springboot.mappers.AlbumMapper;
import nl.novi.les_1_springboot.repositories.AlbumRepository;
import nl.novi.les_1_springboot.repositories.ArtistRepository;
import nl.novi.les_1_springboot.repositories.GenreRepository;
import nl.novi.les_1_springboot.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class AlbumService {

    public final AlbumRepository albumRepository;
    public final ArtistRepository artistRepository;
    public final GenreRepository genreRepository;
    public final PublisherRepository publisherRepository;
    public final AlbumMapper albumMapper;
    public final AlbumExtendedDTOMapper albumExtendedDTOMapper;

    public AlbumService(AlbumRepository albumRepository, ArtistRepository artistRepository, GenreRepository genreRepository, PublisherRepository publisherRepository, AlbumMapper albumMapper, AlbumExtendedDTOMapper albumExtendedDTOMapper) {
        this.albumRepository = albumRepository;
        this.artistRepository = artistRepository;
        this.genreRepository = genreRepository;
        this.publisherRepository = publisherRepository;
        this.albumMapper = albumMapper;
        this.albumExtendedDTOMapper = albumExtendedDTOMapper;
    }

    public AlbumExtendedResponseDto getAlbumById(Long id) {
        AlbumEntity album = albumRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Album " + id + " not found"));

        return albumExtendedDTOMapper.toDto(album);
    }

    public List<AlbumResponseDto> getAllAlbums(){
        List<AlbumEntity> courses = this.albumRepository.findAll();

        return courses
                .stream()
                .map(albumMapper::toDto)
                .toList();
    }

    public AlbumResponseDto createAlbum(AlbumRequestDto albumInput){
        AlbumEntity album = albumMapper.toEntity(albumInput);

        if (albumInput.getGenreId() != null){
         album.setGenre(getGenreEntity(albumInput.getGenreId()));
        }
        if (albumInput.getPublisherId() != null){
            album.setPublisher(getPublisherEntity(albumInput.getPublisherId()));
        }

        return albumMapper.toDto(albumRepository.save(album));
    }

    private GenreEntity getGenreEntity(long genreId){
        return genreRepository.findById(genreId).orElseThrow(() -> new ResourceNotFoundException("genre " + genreId + " not found"));
    }
    private PublisherEntity getPublisherEntity(long publisherId){
        return publisherRepository.findById(publisherId).orElseThrow(() -> new ResourceNotFoundException("publisher " + publisherId + " not found"));
    }

    public AlbumResponseDto updateAlbum(Long id, AlbumRequestDto input){
        AlbumEntity album = albumRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Album " + id + " not found"));

        album.setReleaseYear(input.getReleaseYear());
        album.setTitle(input.getTitle());

        album.setGenre(getGenreEntity(input.getGenreId()));
        album.setPublisher(getPublisherEntity(input.getPublisherId()));

        albumRepository.save(album);

        return albumMapper.toDto(album);
    }

    public void deleteAlbum(Long id){
        Optional<AlbumEntity> optionalAlbum = albumRepository.findById(id);
        if (optionalAlbum.isPresent()){
            Set<StockEntity> stockItems = optionalAlbum.get().getStockItems();
            if (stockItems.isEmpty()){
                albumRepository.deleteById(id);
            }
        }
    }

    public void linkArtist(Long albumId, Long artistId) {
        AlbumEntity album = albumRepository.findById(albumId).orElseThrow(
                () -> new ResourceNotFoundException("Album " + albumId + " not found"));

        ArtistEntity artist = artistRepository.findById(artistId).orElseThrow(
                () -> new ResourceNotFoundException("Artist " + artistId + " not found"));

        Set<ArtistEntity> artistsInAlbum = album.getArtists();
        artistsInAlbum.add(artist);

        album.setArtists(artistsInAlbum);

        albumRepository.save(album);
    }

    public void unlinkArtist(Long albumId, Long artistId) {
        AlbumEntity album = albumRepository.findById(albumId).orElseThrow(
                () -> new ResourceNotFoundException("Album " + albumId + " not found"));

        ArtistEntity artist = artistRepository.findById(artistId).orElseThrow(
                () -> new ResourceNotFoundException("Artist " + artistId + " not found"));

        Set<ArtistEntity> artistsInAlbum = album.getArtists();
        artistsInAlbum.remove(artist);

        album.setArtists(artistsInAlbum);

        albumRepository.save(album);
    }
}

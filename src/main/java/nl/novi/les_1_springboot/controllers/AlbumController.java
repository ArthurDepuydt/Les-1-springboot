package nl.novi.les_1_springboot.controllers;

import nl.novi.les_1_springboot.dto.AlbumExtendedResponseDto;
import nl.novi.les_1_springboot.dto.AlbumRequestDto;
import nl.novi.les_1_springboot.dto.AlbumResponseDto;
import nl.novi.les_1_springboot.dto.ArtistResponseDto;
import nl.novi.les_1_springboot.services.AlbumService;
import nl.novi.les_1_springboot.services.ArtistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    private final AlbumService albumService;
    private final ArtistService artistService;

    public AlbumController(AlbumService albumService, ArtistService artistService) {
        this.albumService = albumService;
        this.artistService = artistService;
    }

    @GetMapping("")
    public ResponseEntity<List<AlbumResponseDto>> getAllAlbums() {
        return ResponseEntity.ok(albumService.getAllAlbums());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumExtendedResponseDto> getAlbumById(@PathVariable Long id){
        return ResponseEntity.ok(albumService.getAlbumById(id));
    }

    @GetMapping("/{id}/artists")
    public ResponseEntity<List<ArtistResponseDto>> getArtistsByAlbum(@PathVariable Long id){
        List<ArtistResponseDto> artists = artistService.getArtistsForAlbum(id);
        return ResponseEntity.ok(artists);
    }

    @PostMapping
    public ResponseEntity<AlbumResponseDto> createAlbum(@RequestBody AlbumRequestDto album){
        AlbumResponseDto newAlbum = albumService.createAlbum(album);
        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + newAlbum.getId()).toUriString());
        return ResponseEntity.created(uri).body(newAlbum);
    }

    @PostMapping("/{albumId}/artists/{artistId}")
    public ResponseEntity<Void> linkArtist(@PathVariable Long albumId, @PathVariable Long artistId) {
        albumService.linkArtist(albumId, artistId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlbumResponseDto> updateAlbum(@PathVariable Long id, @RequestBody AlbumRequestDto album){
        return ResponseEntity.ok(albumService.updateAlbum(id, album));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAlbum(@PathVariable Long id){
        albumService.deleteAlbum(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{albumId}/artists/{artistId}")
    public ResponseEntity<Void> unlinkArtist(@PathVariable Long albumId, @PathVariable Long artistId) {
        albumService.unlinkArtist(albumId, artistId);
        return ResponseEntity.ok().build();
    }
}

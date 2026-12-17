package nl.novi.les_1_springboot.controllers;

import nl.novi.les_1_springboot.dto.ArtistRequestDto;
import nl.novi.les_1_springboot.dto.ArtistResponseDto;
import nl.novi.les_1_springboot.services.ArtistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/artists")
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping("")
    public ResponseEntity<List<ArtistResponseDto>> getAllArtists() {
        return ResponseEntity.ok(artistService.getAllArtists());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArtistResponseDto> getArtistById(@PathVariable Long id) {
        ArtistResponseDto artist = artistService.getArtistById(id);
        return ResponseEntity.ok(artist);
    }

    @PostMapping
    public ResponseEntity<ArtistResponseDto> createArtist(@RequestBody ArtistRequestDto artist){
        ArtistResponseDto newArtist = artistService.createArtist(artist);

        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + newArtist.getId()).toUriString());

        return ResponseEntity.created(uri).body(newArtist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArtistResponseDto> updateArtist(@PathVariable Long id, @RequestBody ArtistRequestDto artist){
        ArtistResponseDto updatedArtist = artistService.updateArtist(id, artist);
        return ResponseEntity.ok(updatedArtist);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deteleArtist(@PathVariable Long id){
        artistService.deleteArtist(id);

        return ResponseEntity.noContent().build();
    }

}

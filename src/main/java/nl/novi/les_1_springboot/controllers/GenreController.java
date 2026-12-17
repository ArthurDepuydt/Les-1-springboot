package nl.novi.les_1_springboot.controllers;

import nl.novi.les_1_springboot.dto.GenreRequestDto;
import nl.novi.les_1_springboot.dto.GenreResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import nl.novi.les_1_springboot.services.GenreService;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping("")
    public ResponseEntity<List<GenreResponseDto>> getAllGenres() {
        return ResponseEntity.ok(genreService.getAllGenres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenreResponseDto> getGenreById(@PathVariable Long id) {
        GenreResponseDto g = genreService.getGenreById(id);
        return ResponseEntity.ok(g);
    }

    @PostMapping
    public ResponseEntity<GenreResponseDto> createGenre(@RequestBody GenreRequestDto g){
        GenreResponseDto createdGenre = genreService.createGenre(g);

        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + createdGenre.getId()).toUriString());

        return ResponseEntity.created(uri).body(createdGenre);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenreResponseDto> updateGenre(@PathVariable Long id, @RequestBody GenreRequestDto g){
        GenreResponseDto updatedGenre = genreService.updateGenre(id, g);
        return ResponseEntity.ok(updatedGenre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deteleGenre(@PathVariable Long id){

        genreService.deleteGenre(id);

        return ResponseEntity.noContent().build();
    }

}

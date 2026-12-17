package nl.novi.les_1_springboot.controllers;


import nl.novi.les_1_springboot.dto.PublisherRequestDto;
import nl.novi.les_1_springboot.dto.PublisherResponseDto;
import nl.novi.les_1_springboot.services.PublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping("")
    public ResponseEntity<List<PublisherResponseDto>> getAllPublishers(){
        return ResponseEntity.ok(publisherService.getAllPublishers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> getPublisherById(@PathVariable Long id){
        PublisherResponseDto p = publisherService.getPublisherById(id);
        return ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<PublisherResponseDto> createPublisher(@RequestBody PublisherRequestDto pe){
        PublisherResponseDto createdPublisher = publisherService.createPublisher(pe);

        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + createdPublisher.getId()).toUriString());

        return ResponseEntity.created(uri).body(createdPublisher);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> updatePublisher(@PathVariable Long id, @RequestBody PublisherRequestDto pe){
        return ResponseEntity.ok(publisherService.updatePublisher(id, pe));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePublisher(@PathVariable Long id){
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }

}

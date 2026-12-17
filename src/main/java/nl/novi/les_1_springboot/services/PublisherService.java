package nl.novi.les_1_springboot.services;

import nl.novi.les_1_springboot.dto.PublisherRequestDto;
import nl.novi.les_1_springboot.dto.PublisherResponseDto;
import nl.novi.les_1_springboot.entities.AlbumEntity;
import nl.novi.les_1_springboot.entities.PublisherEntity;
import nl.novi.les_1_springboot.exception.ResourceNotFoundException;
import nl.novi.les_1_springboot.mappers.PublisherMapper;
import nl.novi.les_1_springboot.repositories.AlbumRepository;
import nl.novi.les_1_springboot.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class PublisherService {

    public final PublisherRepository publisherRepository;
    public final AlbumRepository albumRepository;
    public final PublisherMapper publisherMapper;



    public PublisherService(PublisherRepository publisherRepository, AlbumRepository albumRepository, PublisherMapper publisherMapper) {
        this.publisherRepository = publisherRepository;
        this.albumRepository = albumRepository;
        this.publisherMapper = publisherMapper;
    }

    public PublisherResponseDto getPublisherById(Long id) {
        PublisherEntity publisher = publisherRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Publisher " + id + " not found"));

        return publisherMapper.toDto(publisher);
    }

    public List<PublisherResponseDto> getAllPublishers(){
        List<PublisherEntity> courses = this.publisherRepository.findAll();

        return courses
                .stream()
                .map(publisherMapper::toDto)
                .toList();
    }

    public PublisherResponseDto createPublisher(PublisherRequestDto publisherInput){
        PublisherEntity publisher = publisherMapper.toEntity(publisherInput);

        return publisherMapper.toDto(publisherRepository.save(publisher));
    }

    public PublisherResponseDto updatePublisher(Long id, PublisherRequestDto input){
        PublisherEntity publisher = publisherRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Publisher " + id + " not found"));

        publisher.setName(input.getName());
        publisher.setAddress(input.getAddress());
        publisher.setContactDetails(input.getContactDetails());

        publisherRepository.save(publisher);

        return publisherMapper.toDto(publisher);
    }

    public void deletePublisher(Long id){
        Optional<PublisherEntity> optionalPublisher = publisherRepository.findById(id);
        if (optionalPublisher.isPresent()){
            Set<AlbumEntity> albumsToDelete = optionalPublisher.get().getAlbums();
            for(AlbumEntity album : albumsToDelete){
                album.setPublisher(null);
                albumRepository.save(album);
            }
            publisherRepository.deleteById(id);
        }
    }

}

package nl.novi.les_1_springboot.mappers;

import nl.novi.les_1_springboot.dto.PublisherRequestDto;
import nl.novi.les_1_springboot.dto.PublisherResponseDto;
import nl.novi.les_1_springboot.entities.PublisherEntity;
import org.springframework.stereotype.Component;


@Component
public class PublisherMapper {

    public PublisherEntity toEntity(PublisherRequestDto publisherDto){
        PublisherEntity publisherEntity = new PublisherEntity();

        publisherEntity.setContactDetails(publisherDto.getContactDetails());
        publisherEntity.setAddress(publisherDto.getAddress());
        publisherEntity.setName(publisherDto.getName());

        return  publisherEntity;
    }

    public PublisherResponseDto toDto(PublisherEntity albumEntity){
        PublisherResponseDto publisherDto = new PublisherResponseDto();

        publisherDto.setContactDetails(albumEntity.getContactDetails());
        publisherDto.setAddress(albumEntity.getAddress());
        publisherDto.setName(albumEntity.getName());
        publisherDto.setId(albumEntity.getId());

        return publisherDto;
    }
}

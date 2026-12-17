package nl.novi.les_1_springboot.mappers;

import nl.novi.les_1_springboot.dto.ArtistRequestDto;
import nl.novi.les_1_springboot.dto.ArtistResponseDto;
import nl.novi.les_1_springboot.entities.ArtistEntity;
import org.springframework.stereotype.Component;


@Component
public class ArtistMapper {

    public ArtistEntity toEntity(ArtistRequestDto artistRequestDto){
        ArtistEntity artistEntity = new ArtistEntity();

        artistEntity.setBiography(artistRequestDto.getBiography());
        artistEntity.setName(artistRequestDto.getName());

        return  artistEntity;
    }

    public ArtistResponseDto toDto(ArtistEntity albumEntity){
        ArtistResponseDto artistResponseDto = new ArtistResponseDto();

        artistResponseDto.setBiography(albumEntity.getBiography());
        artistResponseDto.setName(albumEntity.getName());
        artistResponseDto.setId(albumEntity.getId());

        return artistResponseDto;
    }
}

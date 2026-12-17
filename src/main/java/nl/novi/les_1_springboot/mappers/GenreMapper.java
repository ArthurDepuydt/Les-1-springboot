package nl.novi.les_1_springboot.mappers;

import nl.novi.les_1_springboot.dto.GenreRequestDto;
import nl.novi.les_1_springboot.dto.GenreResponseDto;
import nl.novi.les_1_springboot.entities.GenreEntity;
import org.springframework.stereotype.Component;


@Component
public class GenreMapper {

    public GenreEntity toEntity(GenreRequestDto genreDto){
        GenreEntity genreEntity = new GenreEntity();

        genreEntity.setDescription(genreDto.getDescription());
        genreEntity.setName(genreDto.getName());

        return  genreEntity;
    }

    public GenreResponseDto toDto(GenreEntity albumEntity){
        GenreResponseDto genreDto = new GenreResponseDto();

        genreDto.setDescription(albumEntity.getDescription());
        genreDto.setName(albumEntity.getName());
        genreDto.setId(albumEntity.getId());

        return genreDto;
    }
}

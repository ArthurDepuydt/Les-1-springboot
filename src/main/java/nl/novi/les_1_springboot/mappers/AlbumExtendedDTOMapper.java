package nl.novi.les_1_springboot.mappers;

import nl.novi.les_1_springboot.dto.AlbumExtendedResponseDto;
import nl.novi.les_1_springboot.dto.AlbumResponseDto;
import nl.novi.les_1_springboot.dto.StockResponseDto;
import nl.novi.les_1_springboot.entities.AlbumEntity;
import nl.novi.les_1_springboot.entities.StockEntity;
import nl.novi.les_1_springboot.repositories.GenreRepository;
import nl.novi.les_1_springboot.repositories.PublisherRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;


@Component
public class AlbumExtendedDTOMapper extends AlbumMapper{

    private final StockMapper stockMapper;

    public AlbumExtendedDTOMapper(GenreRepository genreRepository, PublisherRepository publisherRepository, GenreMapper genreMapper, PublisherMapper publisherMapper, StockMapper stockMapper) {
        super(genreRepository, publisherRepository, genreMapper, publisherMapper);
        this.stockMapper = stockMapper;
    }

    @Override
    public AlbumExtendedResponseDto toDto(AlbumEntity albumEntity){
        AlbumExtendedResponseDto albumExtendedResponseDto = new AlbumExtendedResponseDto();

        albumExtendedResponseDto.setReleaseYear(albumEntity.getReleaseYear());
        albumExtendedResponseDto.setId(albumEntity.getId());
        albumExtendedResponseDto.setTitle(albumEntity.getTitle());

        if(albumEntity.getGenre() != null) {
            albumExtendedResponseDto.setGenre(genreMapper.toDto(albumEntity.getGenre()));
        }
        if(albumEntity.getPublisher() != null) {
            albumExtendedResponseDto.setPublisher(publisherMapper.toDto(albumEntity.getPublisher()));
        }

        Set<StockEntity> stockItems = albumEntity.getStockItems();

        List<StockResponseDto> stockResponseDtos = stockItems.stream().map(stockMapper::toDto).toList();

        albumExtendedResponseDto.setStockItems(stockResponseDtos);

        return albumExtendedResponseDto;
    }
}

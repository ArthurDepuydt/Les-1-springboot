package nl.novi.les_1_springboot.mappers;

import nl.novi.les_1_springboot.dto.StockRequestDto;
import nl.novi.les_1_springboot.dto.StockResponseDto;
import nl.novi.les_1_springboot.entities.StockEntity;
import org.springframework.stereotype.Component;


@Component
public class StockMapper {

    public StockEntity toEntity(StockRequestDto stockDto){
        StockEntity stockEntity = new StockEntity();

        stockEntity.setPrice(stockDto.getPrice());
        stockEntity.setCondition(stockDto.getCondition());

        return  stockEntity;
    }

    public StockResponseDto toDto(StockEntity albumEntity){
        StockResponseDto stockDto = new StockResponseDto();

        stockDto.setCondition(albumEntity.getCondition());
        stockDto.setPrice(albumEntity.getPrice());
        stockDto.setId(albumEntity.getId());

        return stockDto;
    }
}

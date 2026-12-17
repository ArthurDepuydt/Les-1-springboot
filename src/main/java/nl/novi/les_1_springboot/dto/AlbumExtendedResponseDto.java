package nl.novi.les_1_springboot.dto;

import nl.novi.les_1_springboot.entities.StockEntity;

import java.util.ArrayList;
import java.util.List;

public class AlbumExtendedResponseDto extends AlbumResponseDto{
    public List<StockResponseDto> getStockItems() {
        return stockItems;
    }

    public void setStockItems(List<StockResponseDto> stockItems) {
        this.stockItems = stockItems;
    }

    List<StockResponseDto> stockItems = new ArrayList<>();
}

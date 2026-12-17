package nl.novi.les_1_springboot.services;

import nl.novi.les_1_springboot.dto.StockRequestDto;
import nl.novi.les_1_springboot.dto.StockResponseDto;
import nl.novi.les_1_springboot.entities.AlbumEntity;
import nl.novi.les_1_springboot.entities.ArtistEntity;
import nl.novi.les_1_springboot.entities.StockEntity;
import nl.novi.les_1_springboot.exception.ResourceNotFoundException;
import nl.novi.les_1_springboot.mappers.StockMapper;
import nl.novi.les_1_springboot.repositories.AlbumRepository;
import nl.novi.les_1_springboot.repositories.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    public final StockRepository stockRepository;
    public final AlbumRepository albumRepository;
    public final StockMapper stockMapper;

    public StockService(StockRepository stockRepository, AlbumRepository albumRepository, StockMapper stockMapper) {
        this.stockRepository = stockRepository;
        this.albumRepository = albumRepository;
        this.stockMapper = stockMapper;
    }

    public StockResponseDto getStockById(Long id, Long albumId) {
        StockEntity stock = stockRepository.findByIdAndAlbumId(id, albumId).orElseThrow(
                () -> new ResourceNotFoundException("Stock " + id + " with album " + albumId + " not found"));

        return stockMapper.toDto(stock);
    }

    public List<StockResponseDto> getAllStocks(Long albumId){
        List<StockEntity> courses = this.stockRepository.findByAlbumId(albumId);

        return courses
                .stream()
                .map(stockMapper::toDto)
                .toList();
    }

    public StockResponseDto createStock(StockRequestDto stockInput, Long albumId){
        StockEntity stock = stockMapper.toEntity(stockInput);

        AlbumEntity album = albumRepository.findById(albumId).orElseThrow(
                () -> new ResourceNotFoundException("Artist " + albumId + " not found"));
        stock.setAlbum(album);

        return stockMapper.toDto(stockRepository.save(stock));
    }

    public StockResponseDto updateStock(Long id, StockRequestDto input, Long albumId){
        StockEntity stock = stockRepository.findByIdAndAlbumId(id, albumId).orElseThrow(
                () -> new ResourceNotFoundException("Stock " + id + " with album" + albumId + " not found"));

        stock.setCondition(input.getCondition());
        stock.setPrice(input.getPrice());

        stockRepository.save(stock);

        return stockMapper.toDto(stock);
    }

    public void deleteStock(Long id, Long albumId){
        Optional<StockEntity> optionalStock = stockRepository.findById(id);
        if (optionalStock.isPresent()){
            stockRepository.deleteByIdAndAlbumId(id, albumId);
        }
    }
}

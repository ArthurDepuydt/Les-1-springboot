package nl.novi.les_1_springboot.controllers;

import nl.novi.les_1_springboot.dto.AlbumResponseDto;
import nl.novi.les_1_springboot.dto.StockRequestDto;
import nl.novi.les_1_springboot.dto.StockResponseDto;
import nl.novi.les_1_springboot.services.AlbumService;
import nl.novi.les_1_springboot.services.StockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/albums/{albumId}/stock")
public class StockController {

    private final StockService stockService;
    private final AlbumService albumService;


    public StockController(StockService stockService, AlbumService albumService) {
        this.stockService = stockService;
        this.albumService = albumService;
    }

    @GetMapping("")
    public ResponseEntity<List<StockResponseDto>> getAllStocks(@PathVariable Long albumId) {
        return ResponseEntity.ok(stockService.getAllStocks(albumId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockResponseDto> getStockById(@PathVariable Long id, @PathVariable Long albumId) {
        StockResponseDto stock = stockService.getStockById(id, albumId);
        return ResponseEntity.ok(stock);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<StockResponseDto> createStock(@RequestBody StockRequestDto stock,
                                                        @PathVariable Long albumId){
        StockResponseDto newStock = stockService.createStock(stock, albumId);
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentRequest().path("/" +
                newStock.getId()).toUriString());
        return ResponseEntity.created(uri).body(newStock);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockResponseDto> updateStock(@PathVariable Long id, @RequestBody StockRequestDto stock,
                                                        @PathVariable Long albumId){
        StockResponseDto updatedStock = stockService.updateStock(id, stock, albumId);
        return ResponseEntity.ok(updatedStock);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<?> deteleStock(@PathVariable Long id, @PathVariable Long albumId){
        stockService.deleteStock(id, albumId);

        return ResponseEntity.noContent().build();
    }

}

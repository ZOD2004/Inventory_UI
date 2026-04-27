package com.example.service;

import com.example.dto.MultiWarehouseDto;
import com.example.dto.projection.MultiWarehouseProjection;
import com.example.dto.projection.ProductReorderNode;
import com.example.entity.StockBalances;
import com.example.exceptionutil.StockNotFoundException;
import com.example.repository.StockBalanceRepository;
import com.example.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

@Service
public class CurrentStockService {

    @Autowired
    private WarehouseRepository warehouseRepository;
    private StockBalanceRepository stockBalanceRepository;

    public CurrentStockService(WarehouseRepository warehouseRepository,StockBalanceRepository stockBalanceRepository) {
        this.warehouseRepository = warehouseRepository;
        this.stockBalanceRepository = stockBalanceRepository;
    }
    public List<Object[]> getWarehouseInventory(){
        return warehouseRepository.getWarehouseStockView();
    }

    public List<ProductReorderNode> getReorderQuantity() {
        return warehouseRepository.getReorderQuantity();
    }


    public Page<MultiWarehouseDto> getMultiWarehouseProducts(Pageable pageable) {
        Page<MultiWarehouseProjection> page = warehouseRepository.getMultiWarehouseProducts(pageable);
        return page.map(p -> new MultiWarehouseDto(
                p.getProductId(),
                p.getProductName(),
                p.getActiveWarehouses(),
                p.getTotalStock()
        ));
    }

    private StockBalances.StockId extractStockId(Long warehouseId, Long productId){
        StockBalances.StockId id = new StockBalances.StockId();
        id.setWarehouseId(warehouseId);
        id.setProductId(productId);
        return id;
    }


    @Transactional
    public void patchStock(Long warehouseId, Long productId, Long newStock) {

        StockBalances.StockId id = extractStockId(warehouseId,productId);

        Optional<StockBalances> stock = stockBalanceRepository.findById(id);

        if(stock.isPresent()){
            StockBalances currStockBalance = stock.get();
            currStockBalance.setQuantity(newStock);
            stockBalanceRepository.save(currStockBalance);
        }else{
            throw new StockNotFoundException("Stock with warehouseId: "+warehouseId+" and Stock with productId: "+productId+" not found");
        }

    }

    public void updateStock(StockBalances stockBalances) {
        StockBalances.StockId stockId= stockBalances.getId();
        Optional<StockBalances> stock = stockBalanceRepository.findById(stockId);
        if (stock.isPresent()){
            stockBalanceRepository.save(stockBalances);
        }
        else{
            throw new StockNotFoundException("Stock with warehouseId: "+stockBalances.getWarehouse()+" and Stock with productId: "+stockBalances.getProduct()+" not found");
        }
    }

    public StockBalances addStock(StockBalances stockBalances) {
        Optional<StockBalances> currStockBalance = stockBalanceRepository.findById(stockBalances.getId());
        if(currStockBalance.isPresent()){
            StockBalances st = currStockBalance.get();
            st.setQuantity(stockBalances.getQuantity());
            return stockBalanceRepository.save(st);
        }else{
            throw new StockNotFoundException("Stock Not Found with id"+stockBalances.getId());
        }
    }

    public void deleteStock(Long warehouseId, Long productId) {
        StockBalances.StockId id = extractStockId(warehouseId,productId);
        Optional<StockBalances> stock = stockBalanceRepository.findById(id);

        if(stock.isPresent()){
            stockBalanceRepository.deleteById(id);
        }
        else{
            throw new StockNotFoundException("Stock with warehouseId: "+warehouseId+" and Stock with productId: "+productId+" not found");

        }
    }
}

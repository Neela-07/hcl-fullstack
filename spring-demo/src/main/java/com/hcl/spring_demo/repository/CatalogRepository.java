package com.hcl.spring_demo.repository;

import com.hcl.spring_demo.model.CatalogItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CatalogRepository
        extends JpaRepository<CatalogItem, Integer> {

    List<CatalogItem> findByItemName(String itemName);

    List<CatalogItem> findByUnitPrice(Double unitPrice);

    List<CatalogItem> findByItemNameAndUnitPrice(
            String itemName, Double unitPrice);

    List<CatalogItem> findByItemNameContainingIgnoreCase(
            String itemName);

    List<CatalogItem> findByCategoryIgnoreCase(String category);

    List<CatalogItem> findByBrandIgnoreCase(String brand);
}
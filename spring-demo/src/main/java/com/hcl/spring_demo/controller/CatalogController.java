package com.hcl.spring_demo.controller;

import com.hcl.spring_demo.exception.CatalogNotFoundException;
import com.hcl.spring_demo.model.CatalogItem;
import com.hcl.spring_demo.repository.CatalogRepository;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {

    private final CatalogRepository catalogRepository;

    public CatalogController(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }

    // Add item
    @PostMapping
    public ResponseEntity<CatalogItem> addCatalogItem(
            @Valid @RequestBody CatalogItem catalogItem) {

        CatalogItem savedItem = catalogRepository.save(catalogItem);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    // Get all items
    @GetMapping
    public List<CatalogItem> getAllCatalogItems() {
        return catalogRepository.findAll();
    }

    // Get item by ID
    @GetMapping("/{id}")
    public CatalogItem getCatalogItemById(@PathVariable Integer id) {

        return catalogRepository.findById(id)
                .orElseThrow(() ->
                        new CatalogNotFoundException(
                                "Catalog item not found with id " + id));
    }

    // Update item
    @PutMapping("/{id}")
    public CatalogItem updateCatalogItem(
            @PathVariable Integer id,
            @Valid @RequestBody CatalogItem itemDetails) {

        CatalogItem existingItem = catalogRepository.findById(id)
                .orElseThrow(() ->
                        new CatalogNotFoundException(
                                "Catalog item not found with id " + id));

        existingItem.setItemName(itemDetails.getItemName());
        existingItem.setStockQuantity(itemDetails.getStockQuantity());
        existingItem.setUnitPrice(itemDetails.getUnitPrice());
        existingItem.setCategory(itemDetails.getCategory());
        existingItem.setBrand(itemDetails.getBrand());

        return catalogRepository.save(existingItem);
    }

    // Delete item
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCatalogItem(
            @PathVariable Integer id) {

        CatalogItem existingItem = catalogRepository.findById(id)
                .orElseThrow(() ->
                        new CatalogNotFoundException(
                                "Catalog item not found with id " + id));

        catalogRepository.delete(existingItem);

        return ResponseEntity.ok("Catalog item deleted successfully");
    }

    // Search by exact name
    @GetMapping("/search")
    public List<CatalogItem> searchByName(
            @RequestParam String itemName) {

        return catalogRepository.findByItemName(itemName);
    }

    // Search by partial name
    @GetMapping("/search/contains")
    public List<CatalogItem> searchByNameContains(
            @RequestParam String itemName) {

        return catalogRepository
                .findByItemNameContainingIgnoreCase(itemName);
    }

    // Search by category
    @GetMapping("/category/{category}")
    public List<CatalogItem> getItemsByCategory(
            @PathVariable String category) {

        return catalogRepository.findByCategoryIgnoreCase(category);
    }

    // Search by brand
    @GetMapping("/brand/{brand}")
    public List<CatalogItem> getItemsByBrand(
            @PathVariable String brand) {

        return catalogRepository.findByBrandIgnoreCase(brand);
    }

    // Pagination
    @GetMapping("/pagination")
    public Page<CatalogItem> getCatalogItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return catalogRepository.findAll(pageable);
    }
}
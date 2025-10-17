package com.example.controller;

import com.example.model.*;
import com.example.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService svc;
    public ProductController(ProductService svc) { this.svc = svc; }

    @GetMapping
    public List<ProductDTO> all() {
        return svc.findAll().stream().map(p -> new ProductDTO(p.getId(), p.getName(), p.getPrice())).collect(Collectors.toList());
    }

    @GetMapping("{id}")
    public ResponseEntity<ProductDTO> get(@PathVariable Long id) {
        return svc.findById(id).map(p -> ResponseEntity.ok(new ProductDTO(p.getId(), p.getName(), p.getPrice())))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductDTO> create(@RequestBody Product p) {
        Product saved = svc.save(p);
        ProductDTO dto = new ProductDTO(saved.getId(), saved.getName(), saved.getPrice());
        return ResponseEntity.created(URI.create("/products/" + saved.getId())).body(dto);
    }

    @PutMapping("{id}")
    public ResponseEntity<ProductDTO> update(@PathVariable Long id, @RequestBody Product incoming) {
        return svc.findById(id).map(existing -> {
            existing.setName(incoming.getName());
            existing.setPrice(incoming.getPrice());
            Product saved = svc.save(existing);
            return ResponseEntity.ok(new ProductDTO(saved.getId(), saved.getName(), saved.getPrice()));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (svc.findById(id).isPresent()) {
            svc.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

package com.examen.msproductos.service;

import com.examen.msproductos.dto.ProductoRequest;
import com.examen.msproductos.dto.ProductoResponse;
import com.examen.msproductos.entity.Producto;
import com.examen.msproductos.exception.NotFoundException;
import com.examen.msproductos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public ProductoResponse crear(ProductoRequest req) {
        Producto p = new Producto();
        p.setNombre(req.nombre());
        p.setDescripcion(req.descripcion());
        p.setImagenUrl(req.imagenUrl());
        p.setPrecio(req.precio());
        p.setStock(req.stock());
        Producto saved = repo.save(p);
        return toResponse(saved);
    }

    @Override
    public List<ProductoResponse> listar() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ProductoResponse obtener(Long id) {
        Producto p = repo.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        return toResponse(p);
    }

    @Override
    public ProductoResponse actualizar(Long id, ProductoRequest req) {
        Producto p = repo.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        p.setNombre(req.nombre());
        p.setDescripcion(req.descripcion());
        p.setImagenUrl(req.imagenUrl());
        p.setPrecio(req.precio());
        p.setStock(req.stock());
        Producto saved = repo.save(p);
        return toResponse(saved);
    }

    @Override
    public void eliminar(Long id) {
        Producto p = repo.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        repo.delete(p);
    }

    private ProductoResponse toResponse(Producto p) {
        return new ProductoResponse(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getImagenUrl(),
                p.getPrecio(),
                p.getStock(),
                p.getFechaCreacion()
        );
    }
}
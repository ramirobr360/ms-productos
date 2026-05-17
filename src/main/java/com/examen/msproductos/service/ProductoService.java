package com.examen.msproductos.service;

import com.examen.msproductos.dto.ProductoRequest;
import com.examen.msproductos.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {
    ProductoResponse crear(ProductoRequest req);
    List<ProductoResponse> listar();
    ProductoResponse obtener(Long id);
    ProductoResponse actualizar(Long id, ProductoRequest req);
    void eliminar(Long id);
}
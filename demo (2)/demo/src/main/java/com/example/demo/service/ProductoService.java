package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Producto;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private List<Producto> productos = new ArrayList<>();

    public ProductoService() {
        productos.add(new Producto(1, "Tostadas"));
        productos.add(new Producto(2, "Mauricio"));
        productos.add(new Producto(3, "Pantalon"));
        productos.add(new Producto(4, "Esqueleto"));
        productos.add(new Producto(5, "Montxe"));
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }

    public Producto obtenerProductoPorId(int id) {

        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }

       return null;
    }
}
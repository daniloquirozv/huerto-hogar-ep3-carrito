package com.huertohogar.carrito.carrito.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.huertohogar.carrito.carrito.model.Carrito;
import com.huertohogar.carrito.carrito.repository.CarritoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepository;

    public List<Carrito> findAllCarrito() {
        return carritoRepository.findAll();
    }

    public Carrito findByIdCarrito(Integer id) {
        return carritoRepository.findById(id).orElse(null);
    }

    public Carrito saveCarrito(Carrito carrito) {
        return carritoRepository.save(carrito);
    }

    public Carrito updateCarrito(Carrito carrito) {
        return carritoRepository.save(carrito);
    }

    public void deleteCarrito(Integer id) {
        carritoRepository.deleteById(id);
    }

}

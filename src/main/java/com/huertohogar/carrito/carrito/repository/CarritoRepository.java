package com.huertohogar.carrito.carrito.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.huertohogar.carrito.carrito.model.Carrito;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Integer>{

    @Query("SELECT c FROM Carrito c WHERE c.idCarrito = :carritoId")
    List<Carrito> findByIdCarrito(Carrito carritoId);

    public Carrito findById(int idCarrito);

}

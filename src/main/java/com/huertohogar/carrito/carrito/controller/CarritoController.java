package com.huertohogar.carrito.carrito.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huertohogar.carrito.carrito.model.Carrito;
import com.huertohogar.carrito.carrito.service.CarritoService;

@RestController
@RequestMapping("api/v1/huertohogar/carrito")
public class CarritoController {
    
    @Autowired
    private CarritoService carritoService;

    @GetMapping
    public ResponseEntity<List<Carrito>> getAllCarritos() {
        List<Carrito> carritos = carritoService.findAllCarrito();
        return ResponseEntity.ok(carritos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carrito> buscarPorId(@PathVariable Integer id){
        try {
            Carrito carrito = carritoService.findByIdCarrito(id);
            return ResponseEntity.ok(carrito);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<Carrito> crearCarrito(@RequestBody Carrito carrito){
        try {
            Carrito nuevoCarrito = carritoService.saveCarrito(carrito);
            return ResponseEntity.ok(nuevoCarrito);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Carrito> actualizarCarrito(@PathVariable Integer id, @RequestBody Carrito carrito){
        try {
            Carrito carritoExistente = carritoService.findByIdCarrito(id);
            if (carritoExistente == null) {
                return ResponseEntity.notFound().build();
            }
            carrito.setIdCarrito(id);
            Carrito carritoActualizado = carritoService.saveCarrito(carrito);
            return ResponseEntity.ok(carritoActualizado);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarCarrito(@PathVariable Integer id){
        try {
            Carrito carritoExistente = carritoService.findByIdCarrito(id);
            if (carritoExistente == null) {
                return ResponseEntity.notFound().build();
            }
            carritoService.deleteCarrito(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    

}

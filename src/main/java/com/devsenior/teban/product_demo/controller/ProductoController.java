package com.devsenior.teban.product_demo.controller;

import com.devsenior.teban.product_demo.entity.Producto;
import com.devsenior.teban.product_demo.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de productos
 * Proporciona endpoints para operaciones CRUD de la entidad Producto
 */
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    /**
     * Constructor con inyección de dependencias
     * @param productoService Servicio de productos
     */
    @Autowired
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /**
     * GET /api/productos - Obtiene todos los productos
     * @return Lista de todos los productos con estado HTTP 200
     */
    @GetMapping
    public ResponseEntity<List<Producto>> getAllProductos() {
        try {
            List<Producto> productos = productoService.findAll();
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/productos/{id} - Obtiene un producto por su ID
     * @param id ID del producto a buscar
     * @return Producto encontrado con estado HTTP 200, o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        try {
            Optional<Producto> producto = productoService.findById(id);
            return producto.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * POST /api/productos - Crea un nuevo producto
     * @param producto Producto a crear
     * @return Producto creado con estado HTTP 201, o 400 si hay errores de validación
     */
    @PostMapping
    public ResponseEntity<Producto> createProducto(@RequestBody Producto producto) {
        try {
            Producto nuevoProducto = productoService.create(producto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * PUT /api/productos/{id} - Actualiza un producto existente
     * @param id ID del producto a actualizar
     * @param producto Producto con los datos actualizados
     * @return Producto actualizado con estado HTTP 200, o 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        try {
            Producto productoActualizado = productoService.update(id, producto);
            return ResponseEntity.ok(productoActualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * DELETE /api/productos/{id} - Elimina un producto por su ID
     * @param id ID del producto a eliminar
     * @return Estado HTTP 204 si se eliminó correctamente, o 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        try {
            boolean eliminado = productoService.deleteById(id);
            if (eliminado) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/productos/count - Obtiene el total de productos
     * @return Número total de productos con estado HTTP 200
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getProductoCount() {
        try {
            long count = productoService.count();
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/productos/exists/{id} - Verifica si existe un producto
     * @param id ID del producto a verificar
     * @return true si existe, false si no existe, con estado HTTP 200
     */
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> existsProducto(@PathVariable Long id) {
        try {
            boolean exists = productoService.existsById(id);
            return ResponseEntity.ok(exists);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/productos/search - Busca productos por nombre (simulación de búsqueda)
     * @param nombre Nombre del producto a buscar
     * @return Lista de productos que coinciden con el nombre, con estado HTTP 200
     */
    @GetMapping("/search")
    public ResponseEntity<List<Producto>> searchProductos(@RequestParam String nombre) {
        try {
            if (nombre == null || nombre.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            // Por ahora retornamos todos los productos, pero aquí se podría implementar
            // la lógica de búsqueda real usando el repositorio
            List<Producto> productos = productoService.findAll();
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/productos/health - Endpoint de salud del controlador
     * @return Mensaje de estado con estado HTTP 200
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ProductoController está funcionando correctamente");
    }
}

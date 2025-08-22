package com.devsenior.teban.product_demo.service;

import com.devsenior.teban.product_demo.entity.Producto;
import com.devsenior.teban.product_demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio para la gestión de productos
 * Proporciona operaciones de negocio para la entidad Producto
 */
@Service
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Constructor con inyección de dependencias
     * @param productoRepository Repositorio de productos
     */
    @Autowired
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Obtiene todos los productos
     * @return Lista de todos los productos
     */
    @Transactional(readOnly = true)
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    /**
     * Busca un producto por su ID
     * @param id ID del producto a buscar
     * @return Optional que puede contener el producto o estar vacío
     */
    @Transactional(readOnly = true)
    public Optional<Producto> findById(Long id) {
        validarId(id);
        return productoRepository.findById(id);
    }

    /**
     * Busca un producto por su ID y lanza excepción si no se encuentra
     * @param id ID del producto a buscar
     * @return El producto encontrado
     * @throws RuntimeException si el producto no existe
     */
    @Transactional(readOnly = true)
    public Producto findByIdOrThrow(Long id) {
        validarId(id);
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    /**
     * Guarda un producto (crea uno nuevo o actualiza uno existente)
     * @param producto Producto a guardar
     * @return El producto guardado
     */
    @Transactional
    public Producto save(Producto producto) {
        validarProducto(producto);
        return productoRepository.save(producto);
    }

    /**
     * Valida el ID del producto
     * @param id ID a validar
     * @throws IllegalArgumentException si la validación falla
     */
    private void validarId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo mayor a 0");
        }
    }

    /**
     * Valida todos los campos del producto
     * @param producto Producto a validar
     * @throws IllegalArgumentException si la validación falla
     */
    private void validarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        
        validarNombre(producto.getNombre());
        validarPrecio(producto.getPrecio());
        validarImagen(producto.getImagen());
    }

    /**
     * Valida el nombre del producto
     * @param nombre Nombre a validar
     * @throws IllegalArgumentException si la validación falla
     */
    private void validarNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del producto no puede ser nulo");
        }
        
        String nombreTrim = nombre.trim();
        if (nombreTrim.isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }
        
        if (nombreTrim.length() < 2) {
            throw new IllegalArgumentException("El nombre del producto debe tener al menos 2 caracteres");
        }
        
        if (nombreTrim.length() > 255) {
            throw new IllegalArgumentException("El nombre del producto no puede exceder 255 caracteres");
        }
        
        // Validar que solo contenga letras, números, espacios y caracteres especiales válidos
        if (!nombreTrim.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s\\-_\\.]+$")) {
            throw new IllegalArgumentException("El nombre del producto contiene caracteres no válidos");
        }
    }

    /**
     * Valida el precio del producto
     * @param precio Precio a validar
     * @throws IllegalArgumentException si la validación falla
     */
    private void validarPrecio(Double precio) {
        if (precio == null) {
            throw new IllegalArgumentException("El precio del producto no puede ser nulo");
        }
        
        if (precio < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo");
        }
        
        if (precio > 999999.99) {
            throw new IllegalArgumentException("El precio del producto no puede exceder 999,999.99");
        }
        
        // Validar que no tenga más de 2 decimales
        if (precio * 100 != Math.round(precio * 100)) {
            throw new IllegalArgumentException("El precio del producto no puede tener más de 2 decimales");
        }
    }

    /**
     * Valida la imagen del producto
     * @param imagen URL o ruta de la imagen a validar
     * @throws IllegalArgumentException si la validación falla
     */
    private void validarImagen(String imagen) {
        // La imagen puede ser nula (opcional)
        if (imagen == null) {
            return;
        }
        
        String imagenTrim = imagen.trim();
        
        if (imagenTrim.isEmpty()) {
            throw new IllegalArgumentException("La imagen del producto no puede estar vacía si se proporciona");
        }
        
        if (imagenTrim.length() > 500) {
            throw new IllegalArgumentException("La URL de la imagen no puede exceder 500 caracteres");
        }
        
        // Validar formato de URL básico
        if (imagenTrim.startsWith("http://") || imagenTrim.startsWith("https://")) {
            if (!imagenTrim.matches("^https?://[\\w\\-._~:/?#\\[\\]@!\\$&'\\(\\)\\*\\+,;=.]+$")) {
                throw new IllegalArgumentException("La URL de la imagen no tiene un formato válido");
            }
        } else {
            // Validar ruta local
            if (!imagenTrim.matches("^[\\w\\-._/\\\\]+$")) {
                throw new IllegalArgumentException("La ruta de la imagen local no tiene un formato válido");
            }
        }
    }

    /**
     * Elimina un producto por su ID
     * @param id ID del producto a eliminar
     * @return true si se eliminó correctamente, false si no existía
     */
    @Transactional
    public boolean deleteById(Long id) {
        validarId(id);
        
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Verifica si existe un producto con el ID especificado
     * @param id ID del producto a verificar
     * @return true si existe, false en caso contrario
     */
    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        try {
            validarId(id);
            return productoRepository.existsById(id);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Cuenta el total de productos
     * @return Número total de productos
     */
    @Transactional(readOnly = true)
    public long count() {
        return productoRepository.count();
    }

    /**
     * Actualiza un producto existente
     * @param id ID del producto a actualizar
     * @param producto Producto con los datos actualizados
     * @return El producto actualizado
     * @throws RuntimeException si el producto no existe
     */
    @Transactional
    public Producto update(Long id, Producto producto) {
        validarId(id);
        
        if (producto == null) {
            throw new IllegalArgumentException("El producto a actualizar no puede ser nulo");
        }
        
        // Verificar que el producto existe
        Producto existingProducto = findByIdOrThrow(id);
        
        // Validar los nuevos datos
        validarNombre(producto.getNombre());
        validarPrecio(producto.getPrecio());
        validarImagen(producto.getImagen());
        
        // Actualizar los campos
        existingProducto.setNombre(producto.getNombre());
        existingProducto.setPrecio(producto.getPrecio());
        existingProducto.setImagen(producto.getImagen());
        
        return productoRepository.save(existingProducto);
    }

    /**
     * Crea un nuevo producto
     * @param producto Producto a crear
     * @return El producto creado
     */
    @Transactional
    public Producto create(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto a crear no puede ser nulo");
        }
        
        if (producto.getId() != null) {
            throw new IllegalArgumentException("Para crear un nuevo producto, el ID debe ser nulo");
        }
        
        validarProducto(producto);
        return productoRepository.save(producto);
    }
}

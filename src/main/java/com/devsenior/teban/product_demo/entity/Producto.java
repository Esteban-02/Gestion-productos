package com.devsenior.teban.product_demo.entity;

import jakarta.persistence.*;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Double precio;
    private String imagen;

    /**
     * Constructor por defecto requerido por JPA
     */
    public Producto() {
    }

    /**
     * Constructor con parámetros
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     */
    public Producto(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    /**
     * Constructor con parámetros incluyendo imagen
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param imagen URL o ruta de la imagen del producto
     */
    public Producto(String nombre, Double precio, String imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
    }

    /**
     * Constructor completo con todos los campos
     * @param id ID del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param imagen URL o ruta de la imagen del producto
     */
    public Producto(Long id, String nombre, Double precio, String imagen) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
    }

    // Getters y Setters

    /**
     * Obtiene el ID del producto
     * @return ID del producto
     */
    public Long getId() {
        return id;
    }

    /**
     * Establece el ID del producto
     * @param id ID del producto
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del producto
     * @return Nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del producto
     * @param nombre Nombre del producto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el precio del producto
     * @return Precio del producto
     */
    public Double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto
     * @param precio Precio del producto
     */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    /**
     * Obtiene la imagen del producto
     * @return URL o ruta de la imagen del producto
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Establece la imagen del producto
     * @param imagen URL o ruta de la imagen del producto
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    /**
     * Método toString para representación en cadena del producto
     * @return Representación en cadena del producto
     */
    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", imagen='" + imagen + '\'' +
                '}';
    }

    /**
     * Método equals para comparar productos por ID
     * @param o Objeto a comparar
     * @return true si son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return id != null && id.equals(producto.id);
    }

    /**
     * Método hashCode basado en el ID
     * @return Hash code del producto
     */
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}

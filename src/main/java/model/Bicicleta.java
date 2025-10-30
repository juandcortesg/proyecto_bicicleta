package model;

public class Bicicleta {
    private Integer id;
    private String nombre;
    private String tipo;
    private String marca;
    private Double precio;
    private Integer cantidad;

    public Bicicleta(String nombre, String tipo, String marca, Double precio, Integer cantidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.marca = marca;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Bicicleta(Integer id, String nombre, String tipo, String marca, Double precio, Integer cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.marca = marca;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMarca() {
        return marca;
    }

    public Double getPrecio() {
        return precio;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}

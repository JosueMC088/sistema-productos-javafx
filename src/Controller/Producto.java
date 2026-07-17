package Controller;

public class Producto {
    private int id;
    private String nombre;
    private Double precio;
    private int cantidad;
    private int usuario_id;

    public Producto(int id, String nombre, Double precio, int cantidad, int usuario_id) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.usuario_id = usuario_id;
    }

    public Producto(String nombre, Double precio, int cantidad, int usuario_id) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.usuario_id = usuario_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }

}

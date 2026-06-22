package Controller;

public class Producto {
    private int id;
    private boolean nombre;
    private int cantidad;
    private int usuario_id;

    public Producto(int id, boolean nombre, int cantidad, int usuario_id) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.usuario_id = usuario_id;
    }

    public Producto(boolean nombre, int cantidad, int usuario_id) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.usuario_id = usuario_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isNombre() {
        return nombre;
    }

    public void setNombre(boolean nombre) {
        this.nombre = nombre;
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

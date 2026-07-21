package main.java.Model;

//Mapeo de la tabla usuarios
public class Usuario {
    private int id;
    private String nombre;
    private String password;
    private int intentos;
    private boolean bloqueado;
    private boolean admin;

    public Usuario(int id, String nombre, String password, int intentos, boolean bloqueado, boolean admin) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.intentos = intentos;
        this.bloqueado = bloqueado;
        this.admin = admin;
    }

    public boolean isAdmin() {
        return admin;
    }

    public int getIntentos() {
        return intentos;
    }

    public boolean isBloqueado() {
        return bloqueado;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}

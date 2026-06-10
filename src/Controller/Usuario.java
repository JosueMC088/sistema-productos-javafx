package Controller;

public class Usuario {
    private int id;
    private String nombre;
    private String password;
    private int intentos;
    private boolean bloqueado;

    public Usuario(int id, String nombre, String password, int intentos, boolean bloqueado) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.intentos = intentos;
        this.bloqueado = bloqueado;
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

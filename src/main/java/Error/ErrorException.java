package main.java.Error;

public class ErrorException extends Exception {

    private String mensaje;
    private String tipo;
    private int nomError;

    public ErrorException(String mensaje, String tipo, int nomError) {
        super(mensaje);
        this.tipo = tipo;
        this.nomError = nomError;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getTipo() {
        return tipo;
    }

    public int getNomError() {
        return nomError;
    }

}

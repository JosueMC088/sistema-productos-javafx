package main.java.util;

import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class GestorLog {

    // Creacion la bitacora de reporde de Logger

    private static final Logger milogger = Logger.getLogger("sistema");
    static {
        try {

            FileHandler mifiHandler = new FileHandler("sistema.log", true);
            mifiHandler.setFormatter(new SimpleFormatter());
            milogger.addHandler(mifiHandler);

        } catch (Exception e) {
            System.err.println("No se pudo registrar en la bitacora..");
        }
    }

    public static Logger getLogger(Class<?> clase) {
        return Logger.getLogger("sistema." + clase.getName());
    }

}

package cine.persistencia;

import cine.modelo.Cine;
import java.io.*;

public class PersistenciaDatos {

    private static final String ARCHIVO_CINE = "cine.ser";

    public static void guardar(Cine cine) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARCHIVO_CINE))) {
            out.writeObject(cine);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Cine cargar() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ARCHIVO_CINE))) {
            return (Cine) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new Cine(); 
        }
    }
}

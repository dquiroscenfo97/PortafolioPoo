package cr.ac.ucenfotec.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class Utils {
    public static String[] getProperties() throws Exception {
        String[] propiedades = new String[5];
        Properties propiedadesAccesoBD = new Properties();
        String ruta = "src/cr/ac/ucenfotec/db.properties";

        try {
            propiedadesAccesoBD.load(new FileInputStream(ruta));
            propiedades[0] = propiedadesAccesoBD.getProperty("driver");
            propiedades[1] = propiedadesAccesoBD.getProperty("server");
            propiedades[2] = propiedadesAccesoBD.getProperty("dataBase");
            propiedades[3] = propiedadesAccesoBD.getProperty("user");
            propiedades[4] = propiedadesAccesoBD.getProperty("password");
            return propiedades;
        } catch (Exception e) {
            System.out.println("Error al cargar las credenciales de acceso a la base de datos.");
            throw e;
        }
    }
}
package travelgod.util;
import java.io.File;
/**
 * Constantes globales del sistema TravelGod.
 */
public class Constantes {

    // Directorio base para configuraciones y registros del sistema adaptativo
    public static final String DIRECTORIO_SISTEMA = "config";
    public static final String ARCHIVO_REGISTRO_ADAPTACION =
            DIRECTORIO_SISTEMA + File.separator + "adaptacion_log.json";

    // Estados estándar de reserva
    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_PAGADO = "Pagado";
}
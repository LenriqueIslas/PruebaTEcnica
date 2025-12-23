package PruebaTecnica1;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface DatosContablesProvider {
    BigDecimal obtenerVentasPromedioMensual(String empresaId);

    BigDecimal obtenerPasivos(String empresaId);

    BigDecimal obtenerActivos(String empresaId);

    LocalDate obtenerFechaConstitucion(String empresaId);
}

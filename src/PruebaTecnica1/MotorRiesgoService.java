package PruebaTecnica1;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MotorRiesgoService {

    private final DatosContablesProvider datosContables;
    private final HistorialPagosProvider historialPagos;
    private final VerificacionLegalProvider verificacionLegal;

    public MotorRiesgoService(
            DatosContablesProvider datosContables,
            HistorialPagosProvider historialPagos,
            VerificacionLegalProvider verificacionLegal) {
        this.datosContables = datosContables;
        this.historialPagos = historialPagos;
        this.verificacionLegal = verificacionLegal;
    }

    public NiveldeRiesgo evaluar(SolicitudRiesgo solicitud) {

        String empresaId = solicitud.getEmpresaId();

        // Regla 1 y 6 → rechazo inmediato
        if (historialPagos.tieneDeudaVencidaMayor90Dias(empresaId)
                || verificacionLegal.tieneProcesosLegalesActivos(empresaId)) {
            return NiveldeRiesgo.RECHAZADO;
        }

        NiveldeRiesgo riesgo = NiveldeRiesgo.BAJO;

        // Regla 2
        BigDecimal ventas = datosContables.obtenerVentasPromedioMensual(empresaId);
        if (solicitud.getMontoSolicitado()
                .compareTo(ventas.multiply(BigDecimal.valueOf(8))) > 0) {
            riesgo = NiveldeRiesgo.ALTO;
        }

        // Regla 3
        LocalDate fechaConstitucion = datosContables.obtenerFechaConstitucion(empresaId);
        if (fechaConstitucion.plusMonths(18).isAfter(solicitud.getFechaSolicitud())) {
            riesgo = max(riesgo, NiveldeRiesgo.MEDIO);
        }

        // Regla 4
        BigDecimal pasivos = datosContables.obtenerPasivos(empresaId);
        BigDecimal activos = datosContables.obtenerActivos(empresaId);
        if (pasivos.compareTo(activos) > 0) {
            riesgo = NiveldeRiesgo.ALTO;
        }

        // Regla 5
        int mora = historialPagos.obtenerDiasPromedioMora(empresaId);
        if (mora > 60) {
            riesgo = NiveldeRiesgo.ALTO;
        } else if (mora > 30) {
            riesgo = max(riesgo, NiveldeRiesgo.MEDIO);
        }

        return riesgo;
    }

    private NiveldeRiesgo max(NiveldeRiesgo actual, NiveldeRiesgo nuevo) {
        return actual.ordinal() > nuevo.ordinal() ? actual : nuevo;
    }
}


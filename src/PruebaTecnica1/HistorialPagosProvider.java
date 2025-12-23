package PruebaTecnica1;

public interface HistorialPagosProvider {


        boolean tieneDeudaVencidaMayor90Dias(String empresaId);

        int obtenerDiasPromedioMora(String empresaId);
    }


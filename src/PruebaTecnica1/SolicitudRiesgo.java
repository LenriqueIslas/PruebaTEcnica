package PruebaTecnica1;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SolicitudRiesgo {


    public SolicitudRiesgo(String empresaId, BigDecimal montoSolicitado, ProductoFinanciero productoFinanciero, LocalDate fechaSolicitud) {
        this.empresaId = empresaId;
        this.montoSolicitado = montoSolicitado;
        this.productoFinanciero = productoFinanciero;
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(String empresaId) {
        this.empresaId = empresaId;
    }

    public BigDecimal getMontoSolicitado() {
        return montoSolicitado;
    }

    public void setMontoSolicitado(BigDecimal montoSolicitado) {
        this.montoSolicitado = montoSolicitado;
    }

    public ProductoFinanciero getProductoFinanciero() {
        return productoFinanciero;
    }

    public void setProductoFinanciero(ProductoFinanciero productoFinanciero) {
        this.productoFinanciero = productoFinanciero;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    private String empresaId;
    private BigDecimal montoSolicitado;
    private ProductoFinanciero productoFinanciero;
    private LocalDate fechaSolicitud;

}

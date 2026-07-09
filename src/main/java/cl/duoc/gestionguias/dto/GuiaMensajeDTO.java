package cl.duoc.gestionguias.dto;

import java.io.Serializable;

/**
 * Representa el mensaje que se envía a las colas de RabbitMQ
 * cuando se crea o actualiza una guía de despacho.
 */
public class GuiaMensajeDTO implements Serializable {

    private Long guiaId;
    private String numeroGuia;
    private String transportista;
    private String fecha;
    private String estado;
    private String urlS3;
    private String motivoError; // solo se usa cuando el mensaje va a la cola de errores

    public GuiaMensajeDTO() {
    }

    public GuiaMensajeDTO(Long guiaId, String numeroGuia, String transportista,
                          String fecha, String estado, String urlS3) {
        this.guiaId = guiaId;
        this.numeroGuia = numeroGuia;
        this.transportista = transportista;
        this.fecha = fecha;
        this.estado = estado;
        this.urlS3 = urlS3;
    }

    public Long getGuiaId() { return guiaId; }
    public void setGuiaId(Long guiaId) { this.guiaId = guiaId; }

    public String getNumeroGuia() { return numeroGuia; }
    public void setNumeroGuia(String numeroGuia) { this.numeroGuia = numeroGuia; }

    public String getTransportista() { return transportista; }
    public void setTransportista(String transportista) { this.transportista = transportista; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getUrlS3() { return urlS3; }
    public void setUrlS3(String urlS3) { this.urlS3 = urlS3; }

    public String getMotivoError() { return motivoError; }
    public void setMotivoError(String motivoError) { this.motivoError = motivoError; }
}

package cl.duoc.gestionguias.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Tabla distinta a "guias" (usada en las sumativas anteriores).
 * Aquí se guardan los mensajes que el endpoint de consumo obtiene
 * desde la Cola 1 de RabbitMQ. (Base de datos H2, autorizada por el docente)
 */
@Data
@Entity
@Table(name = "guias_procesadas")
public class GuiaProcesada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long guiaOrigenId;
    private String numeroGuia;
    private String transportista;
    private String fecha;
    private String estado;
    private String urlS3;
    private LocalDateTime fechaProcesado;
}

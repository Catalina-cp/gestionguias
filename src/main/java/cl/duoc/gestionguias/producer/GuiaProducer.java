package cl.duoc.gestionguias.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import cl.duoc.gestionguias.dto.GuiaMensajeDTO;

/**
 * Productor Java para las colas de RabbitMQ.
 *
 * Regla de negocio: toda guía generada/actualizada se intenta enviar a la
 * Cola 1. Si la publicación falla (ej. RabbitMQ caído, exchange no
 * disponible, error de serialización, etc.), el mismo mensaje se reenvía
 * a la Cola 2, que concentra todos los mensajes con error.
 */
@Component
public class GuiaProducer {

    private static final Logger log = LoggerFactory.getLogger(GuiaProducer.class);

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.routingkey1}")
    private String routingKey1;

    @Value("${app.rabbitmq.routingkey2}")
    private String routingKey2;

    public GuiaProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarGuia(GuiaMensajeDTO mensaje) {
        try {
            rabbitTemplate.convertAndSend(exchangeName, routingKey1, mensaje);
            log.info("Guía {} publicada correctamente en Cola 1", mensaje.getNumeroGuia());
        } catch (Exception e) {
            log.error("Fallo al publicar la guía {} en Cola 1: {}. Se enviará a Cola 2 (errores)",
                    mensaje.getNumeroGuia(), e.getMessage());
            enviarAColaErrores(mensaje, e.getMessage());
        }
    }

    private void enviarAColaErrores(GuiaMensajeDTO mensaje, String motivoError) {
        try {
            mensaje.setMotivoError(motivoError);
            rabbitTemplate.convertAndSend(exchangeName, routingKey2, mensaje);
            log.warn("Guía {} enviada a Cola 2 (errores)", mensaje.getNumeroGuia());
        } catch (Exception ex) {
            // Si incluso la cola de errores falla (ej. RabbitMQ totalmente caído),
            // lo dejamos registrado en logs para no perder trazabilidad.
            log.error("No fue posible publicar ni siquiera en la Cola 2 para la guía {}: {}",
                    mensaje.getNumeroGuia(), ex.getMessage());
        }
    }
}

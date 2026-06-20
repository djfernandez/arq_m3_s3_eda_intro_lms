package pe.edu.tecsup.lms.notifications.application.eventhandler;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import pe.edu.tecsup.lms.courses.domain.event.CourseCreatedEvent;
import pe.edu.tecsup.lms.courses.domain.event.CoursePublishedEvent;
import pe.edu.tecsup.lms.shared.infrastructure.config.RabbitMQConfig;

/**
 * Es el consumidor de eventos
 */
@Slf4j
@Component
public class CourseEventHandler {

    // @EventListener
    @RabbitListener(queues = RabbitMQConfig.COURSE_QUEUE)
    public void handleCourseCreated(CourseCreatedEvent event) {
        log.info("[RabbitMQ] Course created event received: {}", event);

    }

    @RabbitListener(queues = RabbitMQConfig.PUBLISHED_QUEUE)
    public void handleCoursePublished(CoursePublishedEvent event) {
        log.info("[RabbitMQ] Course published event received: {}", event);

    }

}

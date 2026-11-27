package com.algaworks.algasensors.temperature_monitoring.infrastructure.rabbitmq;

import com.algaworks.algasensors.temperature_monitoring.api.model.TemperatureLogData;
import com.algaworks.algasensors.temperature_monitoring.domain.service.TempetureMonitoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import static com.algaworks.algasensors.temperature_monitoring.infrastructure.rabbitmq.RabbitMQConfig.QUEUE;

@Component
@RequiredArgsConstructor
public class RabbitMQListener {

    private final TempetureMonitoringService  tempetureMonitoringService;

    @RabbitListener(queues = QUEUE)
    public void handle(@Payload TemperatureLogData temperatureLogData) {
        tempetureMonitoringService.processTemperatureReading(temperatureLogData);
    }

}

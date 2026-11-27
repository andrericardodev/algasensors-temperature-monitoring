package com.algaworks.algasensors.temperature_monitoring.infrastructure.rabbitmq;

import com.algaworks.algasensors.temperature_monitoring.api.model.TemperatureLogData;
import com.algaworks.algasensors.temperature_monitoring.domain.service.TempetureMonitoringService;
import io.hypersistence.tsid.TSID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Map;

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

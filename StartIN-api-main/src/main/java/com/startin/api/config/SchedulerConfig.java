package com.startin.api.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Ativa agendador apenas quando ENABLE_BACKEND_SCHEDULER=true para permitir sleep no Railway. */
@Configuration
@EnableScheduling
@ConditionalOnProperty(name = "startin.scheduler.enabled", havingValue = "true")
public class SchedulerConfig {
}

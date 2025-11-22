package com.food.ordering.springboot4demo.beanregistrar

import org.springframework.beans.factory.BeanRegistrar
import org.springframework.beans.factory.BeanRegistry
import org.springframework.core.env.Environment

// 프로그래밍으로 빈을 등록 및 처리가 가능한 방법
class MessageServiceRegistrar: BeanRegistrar {
    override fun register(registry: BeanRegistry, env: Environment) {
        val messageType = env.getProperty("message.service.type") ?: "SMS"
        when (messageType) {
            "Email" -> registry.registerBean("messageService", EmailMessageService::class.java) {
                it.description("This is an email message service.")
            }
            "SMS" -> registry.registerBean("messageService", SmsMessageService::class.java) {
                it.description("This is an SMS message service.")
            }
            else -> throw IllegalArgumentException("Unsupported message service type: $messageType")
        }
    }
}
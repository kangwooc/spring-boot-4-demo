package com.food.ordering.springboot4demo.beanregistrar

import org.springframework.stereotype.Component

@Component
class SmsMessageService: MessageService {
    override fun getMessage(): String {
        return "This is an SMS message."
    }

    override fun getServiceType(): String {
        return "SMS"
    }
}
package com.food.ordering.springboot4demo.beanregistrar

import org.springframework.stereotype.Component

@Component
class EmailMessageService : MessageService {
    override fun getMessage(): String {
        return "This is an email message."
    }

    override fun getServiceType(): String {
        return "Email"
    }
}
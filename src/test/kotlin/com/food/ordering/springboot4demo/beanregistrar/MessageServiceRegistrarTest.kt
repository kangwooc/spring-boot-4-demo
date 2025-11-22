package com.food.ordering.springboot4demo.beanregistrar

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.ApplicationContext
import org.springframework.test.context.TestPropertySource


@SpringBootTest
@TestPropertySource(properties = ["message.service.type=Email"])
class MessageServiceRegistrationTest {
    @Autowired
    private val context: ApplicationContext? = null

    @Test
    fun shouldRegisterEmailMessageService() {
        val service: MessageService = context!!.getBean("messageService", MessageService::class.java)

        assertThat(service).isInstanceOf(EmailMessageService::class.java)
        assertThat(service.getServiceType()).isEqualTo("Email")
    }
}
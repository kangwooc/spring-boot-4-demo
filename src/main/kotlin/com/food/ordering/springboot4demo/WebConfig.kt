package com.food.ordering.springboot4demo

import com.food.ordering.springboot4demo.beanregistrar.MessageServiceRegistrar
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

@Configuration
@Import(MessageServiceRegistrar::class)
class WebConfig {
}
package com.example.foobar

import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication
import org.springframework.context.annotation.Bean

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
class FooBarAutoConfiguration {
    @Bean
    fun fooBarHeaderFilter() = FooBarHeaderFilter()
}

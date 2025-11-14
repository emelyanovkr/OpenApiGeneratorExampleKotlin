package com.fidd.api.invoker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.ComponentScan

@SpringBootApplication
@ComponentScan(basePackages = ["com.fidd.api.invoker", "com.fidd.api.controller", "com.fidd.api.model"])
class Application

fun main(args: Array<String>) {
    runApplication<Application>(*args)
}

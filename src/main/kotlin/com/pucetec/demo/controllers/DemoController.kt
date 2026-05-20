package com.pucetec.demo.controllers

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class DemoController {

    // Corregido: sin 'open' y sin 'clazz ='
    private val logger = LoggerFactory.getLogger(DemoController::class.java)

    @GetMapping("/api/hello")
    fun sayHello(): String {
        return "hello World"
    }

    @GetMapping("/api/hello-object")
    fun sayHelloObject(): Response {
        return Response(
            message = "Hello World",
            from = "Spring Framework",
        )
    }

    // Existen diferentes tipos de log
    // Se conocen como NIVELES de log
    // INFO, WARN, ERROR

    @GetMapping("/api/warn")
    fun warn(): Response {
        // Corregido: se quitó ': String' porque es redundante
        val message = "Este es un mensaje informativo"
        logger.warn(message)
        return Response(
            message = message,
            from = "Spring Framework",
        )
    }

    @GetMapping("/api/info")
    fun info(): Response {
        val message = "Este es un mensaje informativo"
        logger.info(message)
        return Response(
            message = message,
            from = "Spring Framework",
        )
    }

    @GetMapping("/api/error")
    fun error(): Response {
        val message = "Este es un mensaje informativo"
        logger.error(message)
        return Response(
            message = message,
            from = "Spring Framework",
        )
    }
}

data class Response(
    var message: String,
    val from: String
)
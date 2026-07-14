package com.deveshsharm.email_sending_app.controller

import com.deveshsharm.email_sending_app.service.EmailService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/email")
class EmailController(
    private val emailService: EmailService
) {

    @GetMapping("/send")
    fun sendEmail(): String {

        emailService.sendEmail(
            "deveshsharma1009@gmail.com",
            "Welcome",
            "Hello from Spring Boot"
        )

        return "Email Sent"
    }

}
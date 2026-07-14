package com.deveshsharm.email_sending_app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class EmailSendingAppApplication

fun main(args: Array<String>) {
	runApplication<EmailSendingAppApplication>(*args)
}

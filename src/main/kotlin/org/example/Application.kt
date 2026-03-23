package org.example

import io.micronaut.runtime.Micronaut

/**
 * Main application entry point.
 * Starts the Micronaut HTTP server.
 */
object Application {
    @JvmStatic
    fun main(args: Array<String>) {
        Micronaut.build()
            .packages("org.example")
            .start()
    }
}

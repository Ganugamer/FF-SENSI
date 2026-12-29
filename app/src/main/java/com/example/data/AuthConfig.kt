package com.example.data

/**
 * Edit these credentials anytime to change the app login.
 * Note: Stored locally on-device for simple access gating.
 */
object AuthConfig {
    const val VALID_USERNAME: String = "ganugamer69"
    const val VALID_PASSWORD: String = "ganu@4574"

    fun validate(username: String, password: String): Boolean {
        return username.trim() == VALID_USERNAME && password == VALID_PASSWORD
    }
}

package com.fidd.api.model

import com.fasterxml.jackson.annotation.JsonProperty
import io.swagger.v3.oas.annotations.media.Schema
import java.io.Serializable

/**
 *
 * @param name
 * @param email
 */
data class UserCreateRequest(

    @Schema(example = "Ivan Petrov", required = true, description = "")
    @get:JsonProperty("name", required = true) val name: kotlin.String,

    @Schema(example = "ivan@example.com", required = true, description = "")
    @get:JsonProperty("email", required = true) val email: kotlin.String
) : Serializable {

    companion object {
        private const val serialVersionUID: kotlin.Long = 1
    }
}


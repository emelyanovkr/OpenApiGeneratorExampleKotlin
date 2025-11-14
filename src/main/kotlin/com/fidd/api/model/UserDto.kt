package com.fidd.api.model

import com.fasterxml.jackson.annotation.JsonProperty
import io.swagger.v3.oas.annotations.media.Schema
import java.io.Serializable

/**
 *
 * @param id
 * @param name
 * @param email
 * @param createdAt
 */
data class UserDto(

    @Schema(example = "1", description = "")
    @get:JsonProperty("id") val id: kotlin.Int? = null,

    @Schema(example = "Ivan Petrov", description = "")
    @get:JsonProperty("name") val name: kotlin.String? = null,

    @Schema(example = "ivan@example.com", description = "")
    @get:JsonProperty("email") val email: kotlin.String? = null,

    @Schema(example = "null", description = "")
    @get:JsonProperty("createdAt") val createdAt: java.time.OffsetDateTime? = null
) : Serializable {

    companion object {
        private const val serialVersionUID: kotlin.Long = 1
    }
}


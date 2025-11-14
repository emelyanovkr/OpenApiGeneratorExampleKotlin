package com.fidd.api.controller

import com.fidd.api.model.UserCreateRequest
import com.fidd.api.model.UserDto
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.ArraySchema
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RestController

@RestController
@Validated
@RequestMapping("\${api.base-path:}")
class UserApiController() {

    @Operation(
        summary = "Create new user",
        operationId = "createUser",
        description = """""",
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "User created",
                content = [Content(schema = Schema(implementation = UserDto::class))]
            )]
    )
    @RequestMapping(
        method = [RequestMethod.POST],
        value = ["/users"],
        produces = ["application/json"],
        consumes = ["application/json"]
    )
    fun createUser(
        @Parameter(
            description = "",
            required = true
        ) @Valid @RequestBody userCreateRequest: UserCreateRequest
    ): ResponseEntity<UserDto> {
        return ResponseEntity(HttpStatus.NOT_IMPLEMENTED)
    }

    @Operation(
        summary = "Get list of users",
        operationId = "getUsers",
        description = """""",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "List of users",
                content = [Content(array = ArraySchema(schema = Schema(implementation = UserDto::class)))]
            )]
    )
    @RequestMapping(
        method = [RequestMethod.GET],
        value = ["/users"],
        produces = ["application/json"]
    )
    fun getUsers(): ResponseEntity<List<UserDto>> {
        return ResponseEntity(HttpStatus.NOT_IMPLEMENTED)
    }
}

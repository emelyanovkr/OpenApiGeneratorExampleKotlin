package com.fidd.api.controller

import com.fidd.api.model.TaskDto
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.ArraySchema
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RestController

@RestController
@Validated
@RequestMapping("\${api.base-path:}")
class TaskApiController() {

    @Operation(
        summary = "Get tasks for a specific user",
        operationId = "getUserTasks",
        description = """""",
        responses = [ApiResponse(
            responseCode = "200",
            description = "List of user tasks",
            content = [Content(array = ArraySchema(schema = Schema(implementation = TaskDto::class)))]
        )]
    )
    @RequestMapping(
        method = [RequestMethod.GET], value = ["/users/{userId}/tasks"], produces = ["application/json"]
    )
    fun getUserTasks(
        @Parameter(
            description = "", required = true
        ) @PathVariable("userId") userId: kotlin.Int
    ): ResponseEntity<List<TaskDto>> {
        return ResponseEntity(HttpStatus.NOT_IMPLEMENTED)
    }
}

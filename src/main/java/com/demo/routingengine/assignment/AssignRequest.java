package com.demo.routingengine.assignment;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record AssignRequest(
        @NotNull(message = "Client ID must not be null")
        Long clientId,
        @NotNull(message = "Required skills must be not null")
        @NotEmpty(message = "Required skills must not be empty")
        Set<Skill> requiredSkills
) {
}

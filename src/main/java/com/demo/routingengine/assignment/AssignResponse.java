package com.demo.routingengine.assignment;

import java.util.Set;

public record AssignResponse(Long clientId,
                             Long operatorId,
                             String operatorName,
                             Set<Skill> requiredSkills) {
}

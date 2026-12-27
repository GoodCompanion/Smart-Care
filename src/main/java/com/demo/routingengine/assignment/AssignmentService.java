package com.demo.routingengine.assignment;

import com.demo.routingengine.assignment.repository.OperatorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Service
public class AssignmentService {

    private final OperatorRepository repository;

    @Autowired
    public AssignmentService(OperatorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AssignResponse assign(AssignRequest request) {
        List<Operator> availableOperators = repository.findAllByStatus(OperatorStatus.AVAILABLE);
        Operator selectedOperator = availableOperators.stream()
                .max(Comparator.comparingInt(operator -> calculateScore(operator.getSkills(), request.requiredSkills())))
                .orElseThrow(() -> new EntityNotFoundException("No available operators found"));
        selectedOperator.markAsBusy();
        return new AssignResponse(request.clientId(), selectedOperator.getId(), selectedOperator.getName(), selectedOperator.getSkills());
    }

    @Transactional
    public int markAllAsAvailable() {
        List<Operator> availableOperators = repository.findAllByStatus(OperatorStatus.BUSY);
        for (Operator operator : availableOperators) {
            operator.markAsAvailable();
        }
        return availableOperators.size();
    }

    private int calculateScore(Set<Skill> operatorSkills, Set<Skill> requiredSkills) {
        int score = 0;
        for (Skill skill : requiredSkills) {
            if (operatorSkills.contains(skill)) {
                score++;
            }
        }
        return score;

    }
}

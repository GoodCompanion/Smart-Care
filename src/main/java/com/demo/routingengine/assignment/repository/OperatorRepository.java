package com.demo.routingengine.assignment.repository;

import com.demo.routingengine.assignment.Operator;
import com.demo.routingengine.assignment.OperatorStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperatorRepository extends JpaRepository<Operator, Long> {

    List<Operator> findAllByStatus(OperatorStatus status);
}

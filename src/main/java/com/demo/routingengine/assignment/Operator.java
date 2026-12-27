package com.demo.routingengine.assignment;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "operators")
public class Operator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperatorStatus status;

    @ElementCollection(targetClass = Skill.class)
    @CollectionTable(name = "operator_skills", joinColumns = @JoinColumn(name = "operator_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "skill", nullable = false)
    private Set<Skill> skills = new HashSet<>();

    protected Operator() {
    }

    private Operator(String name, OperatorStatus status, Set<Skill> skills) {
        this.name = name;
        this.status = status;
        this.skills = new HashSet<>(skills);
    }

    public static Operator create(String name, Set<Skill> skills) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Operator name must not be blank");
        }
        if (skills == null || skills.isEmpty()) {
            throw new IllegalArgumentException("Operator skills must nor be empty");
        }
        return new Operator(name, OperatorStatus.AVAILABLE, skills);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void rename(String name) {
        this.name = name;
    }

    public OperatorStatus getStatus() {
        return status;
    }

    public void markAsBusy() {
        this.status = OperatorStatus.BUSY;
    }

    public void markAsAvailable() {
        this.status = OperatorStatus.AVAILABLE;
    }

    public void markAsOffline() {
        this.status = OperatorStatus.OFFLINE;
    }

    public Set<Skill> getSkills() {
        return Set.copyOf(skills);
    }

    public void addSkill(Skill skill) {
        this.skills.add(skill);
    }

    public void removeSkill(Skill skill) {
        this.skills.remove(skill);
    }
}

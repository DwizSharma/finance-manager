package com.financemanager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {

    public enum Type { INCOME, EXPENSE }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g. Salary, Groceries, Rent, Entertainment

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    public Category() {}

    public Category(String name, Type type) {
        this.name = name;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }
}

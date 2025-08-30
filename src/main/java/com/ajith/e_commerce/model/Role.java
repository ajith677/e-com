package com.ajith.e_commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Role {
    private UUID id;
    private String name;
    private String description;
    @ManyToMany(mappedBy = "roles")
    private Set<Users> users;
}

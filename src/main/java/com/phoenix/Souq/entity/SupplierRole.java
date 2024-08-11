package com.phoenix.Souq.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(
        name = "supplier_role"
        , uniqueConstraints = {
        @UniqueConstraint(columnNames = "authority")
}
)
@Setter
@Getter
@Data
public class SupplierRole implements GrantedAuthority {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "supplier_role_id")
    private Long id;

    @Column(name = "authority", nullable = false, unique = true)
    private String authority;
}

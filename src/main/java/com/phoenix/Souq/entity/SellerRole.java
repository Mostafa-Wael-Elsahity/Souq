package com.phoenix.Souq.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "seller_role")
@Getter
@Setter
@Data
public class SellerRole implements GrantedAuthority {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "seller_role_id")
    private Long id;

    @Column(name = "authority")
    private String authority;


}

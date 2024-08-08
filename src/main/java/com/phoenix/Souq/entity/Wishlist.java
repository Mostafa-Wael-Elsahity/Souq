package com.phoenix.Souq.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wishlist", uniqueConstraints = @UniqueConstraint(columnNames = "user_id"))
@Data
@Setter
@Getter
public class Wishlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

}

package com.phoenix.Souq.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "token_supplier")
@Getter
@Setter
@Data
@NoArgsConstructor
public class TokenSupplier {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "token", length = 512)
    private String token;

    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;


    public TokenSupplier(String token, Supplier supplier) {
        this.token = token;
        this.supplier = supplier;
    }

}

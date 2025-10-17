package com.phoenix.Souq.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "token_seller")
@Getter
@Setter
@Data
@NoArgsConstructor
public class TokenSeller {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "token", length = 512)
    private String token;

    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "seller_id")
    private Seller seller;


    public TokenSeller(String token, Seller seller) {
        this.token = token;
        this.seller = seller;
    }
}

package com.phoenix.Souq.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "token_customer_support")
@Getter
@Setter
@Data
@NoArgsConstructor
public class TokenCustomerSupport {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "token", length = 512)
    private String token;

    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "customer_support_id")
    private CustomerSupport customerSupport;


    public TokenCustomerSupport(String token, CustomerSupport customerSupport) {
        this.token = token;
        this.customerSupport = customerSupport;
    }
}

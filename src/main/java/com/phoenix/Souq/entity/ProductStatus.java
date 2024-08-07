package com.phoenix.Souq.entity;

public enum ProductStatus {
    ACTIVE,       // Product is available for sale
    INACTIVE,     // Product is not available for sale
    DELETED,      // Product has been removed from the catalog
    SOLD,         // Product has been sold
    PENDING,      // Product is pending approval or processing
    REJECTED,     // Product listing has been rejected
    SHIPPED,      // Product has been shipped to the customer
    DELIVERED,    // Product has been delivered to the customer
    RETURNED,     // Product has been returned by the customer
    OUT_OF_STOCK  // Product is out of stock
}
package com.phoenix.Souq.service;

import com.phoenix.Souq.entity.*;
import com.phoenix.Souq.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    @Autowired
    private TokenSupplierRepository tokenSupplierRepository;

    @Autowired
    private TokenAdminRepository tokenAdminRepository;

    @Autowired
    private TokenCustomerRepository tokenCustomerRepository;

    @Autowired
    private TokenSellerRepository tokenSellerRepository;

    @Autowired
    private TokenCustomerSupportRepository tokenCustomerSupportRepository;


    public boolean isTokenSupplierExist(String token) {
        return tokenSupplierRepository.existsByToken(token);
    }

    public boolean isTokenAdminExist(String token) {
        return tokenAdminRepository.existsByToken(token);
    }

    public boolean isTokenCustomerExist(String token) {
        return tokenCustomerRepository.existsByToken(token);
    }

    public boolean isTokenSellerExist(String token) {
        return tokenSellerRepository.existsByToken(token);
    }

    public boolean isTokenCustomerSupportExist(String token) {
        return tokenCustomerSupportRepository.existsByToken(token);
    }

    public void deleteTokenSupplier(String token) {
        tokenSupplierRepository.deleteByToken(token);
    }

    public void deleteTokenAdmin(String token) {
        tokenAdminRepository.deleteByToken(token);
    }

    public void deleteTokenCustomer(String token) {
        tokenCustomerRepository.deleteByToken(token);
    }

    public void deleteTokenSeller(String token) {
        tokenSellerRepository.deleteByToken(token);
    }

    public void deleteTokenCustomerSupport(String token) {
        tokenCustomerSupportRepository.deleteByToken(token);
    }

    public Admin getAdminByTokenSupplier(String token) {
        TokenAdmin tokenAdmin = tokenAdminRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Token not found"));
        return tokenAdmin.getAdmin();
    }

    public Supplier getSupplierByTokenSupplier(String token) {
        TokenSupplier tokenSupplier = tokenSupplierRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Token not found"));
        return tokenSupplier.getSupplier();
    }

    public Customer getCustomerByTokenCustomer(String token) {
        TokenCustomer tokenCustomer = tokenCustomerRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Token not found"));
        return tokenCustomer.getCustomer();
    }

    public Seller getSellerByTokenSeller(String token) {
        TokenSeller tokenSeller = tokenSellerRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Token not found"));
        return tokenSeller.getSeller();
    }

    public CustomerSupport getCustomerSupportByTokenCustomerSupport(String token) {
        TokenCustomerSupport tokenCustomerSupport = tokenCustomerSupportRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Token not found"));
        return tokenCustomerSupport.getCustomerSupport();
    }

    public void saveOrUpdateTokenAdmin(String token, Admin admin) {
        TokenAdmin existingToken = tokenAdminRepository.findByAdminId(admin.getId()).orElse(null);
        if (existingToken != null) {
            existingToken.setToken(token);
            tokenAdminRepository.save(existingToken);
        } else {
            tokenAdminRepository.save(new TokenAdmin(token, admin));
        }
    }

    public void saveOrUpdateTokenSupplier(String token, Supplier supplier) {
        TokenSupplier existingToken = tokenSupplierRepository.findBySupplierId(supplier.getId()).orElse(null);
        if (existingToken != null) {
            existingToken.setToken(token);
            tokenSupplierRepository.save(existingToken);
        } else {
            tokenSupplierRepository.save(new TokenSupplier(token, supplier));
        }
    }

    public void saveOrUpdateTokenCustomer(String token, Customer customer) {
        TokenCustomer existingToken = tokenCustomerRepository.findByCustomerId(customer.getId()).orElse(null);
        if (existingToken != null) {
            existingToken.setToken(token);
            tokenCustomerRepository.save(existingToken);
        } else {
            tokenCustomerRepository.save(new TokenCustomer(token, customer));
        }
    }

    public void saveOrUpdateTokenSeller(String token, Seller seller) {
        TokenSeller existingToken = tokenSellerRepository.findBySellerId(seller.getId()).orElse(null);
        if (existingToken != null) {
            existingToken.setToken(token);
            tokenSellerRepository.save(existingToken);
        } else {
            tokenSellerRepository.save(new TokenSeller(token, seller));
        }
    }

    public void saveOrUpdateTokenCustomerSupport(String token, CustomerSupport customerSupport) {
        TokenCustomerSupport existingToken = tokenCustomerSupportRepository.findByCustomerSupportId(customerSupport.getId()).orElse(null);
        if (existingToken != null) {
            existingToken.setToken(token);
            tokenCustomerSupportRepository.save(existingToken);
        } else {
            tokenCustomerSupportRepository.save(new TokenCustomerSupport(token, customerSupport));
        }
    }

    public void deleteByTypeAndToken(String type, String token) {
        switch (type) {
            case "admin":
                deleteTokenAdmin(token);
                break;
            case "supplier":
                deleteTokenSupplier(token);
                break;
            case "customer":
                deleteTokenCustomer(token);
                break;
            case "seller":
                deleteTokenSeller(token);
                break;
            case "customer_support":
                deleteTokenCustomerSupport(token);
                break;
            default:
                throw new RuntimeException("Invalid type");
        }
    }

    public void saveByTypeAndToken(String type, String token, Object object) {
        switch (type) {
            case "admin":
                saveOrUpdateTokenAdmin(token, (Admin) object);
                break;
            case "supplier":
                saveOrUpdateTokenSupplier(token, (Supplier) object);
                break;
            case "customer":
                saveOrUpdateTokenCustomer(token, (Customer) object);
                break;
            case "seller":
                saveOrUpdateTokenSeller(token, (Seller) object);
                break;
            case "customer_support":
                saveOrUpdateTokenCustomerSupport(token, (CustomerSupport) object);
                break;
            default:
                throw new RuntimeException("Invalid type");
        }
    }

    public Object getEntityByTypeAndToken(String type, String token) {
        switch (type) {
            case "admin":
                return getAdminByTokenSupplier(token);
            case "supplier":
                return getSupplierByTokenSupplier(token);
            case "customer":
                return getCustomerByTokenCustomer(token);
            case "seller":
                return getSellerByTokenSeller(token);
            case "customer_support":
                return getCustomerSupportByTokenCustomerSupport(token);
            default:
                throw new RuntimeException("Invalid type");
        }
    }

    public boolean isTokenExist(String type, String token) {
        switch (type) {
            case "admin":
                return isTokenAdminExist(token);
            case "supplier":
                return isTokenSupplierExist(token);
            case "customer":
                return isTokenCustomerExist(token);
            case "seller":
                return isTokenSellerExist(token);
            case "customer_support":
                return isTokenCustomerSupportExist(token);
            default:
                throw new RuntimeException("Invalid type");
        }
    }

    public Object getObjectByTokenAndType(String token, String type) {
        switch (type) {
            case "admin":
                return getAdminByTokenSupplier(token);
            case "supplier":
                return getSupplierByTokenSupplier(token);
            case "customer":
                return getCustomerByTokenCustomer(token);
            case "seller":
                return getSellerByTokenSeller(token);
            case "customer_support":
                return getCustomerSupportByTokenCustomerSupport(token);
            default:
                throw new RuntimeException("Invalid type");
        }
    }

}

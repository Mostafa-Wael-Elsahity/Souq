package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    List<Admin> findAll();

    Optional<Admin> findByUsername(String username);

    Admin findByEmail(String email);

    Admin findByEmailAndPassword(String email, String password);

    Admin findByEmailAndIdNot(String email, Long id);

    Admin findByEmailAndPasswordAndIdNot(String email, String password, Long id);

    Admin findByEmailAndIdNotAndEmail(String email, Long id, String email2);

    Admin findByEmailAndPasswordAndIdNotAndEmail(String email, String password, Long id, String email2);

    Admin findByEmailAndPasswordAndIdNotAndEmailAndEmail(String email, String password, Long id, String email2, String email3);

}

package com.gameficating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gameficating.model.Certificate;

public interface CertificateRepository extends JpaRepository<Certificate, Long> 
{
    List<Certificate> findByName(Long id);
} 
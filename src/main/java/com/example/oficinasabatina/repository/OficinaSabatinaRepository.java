package com.example.oficinasabatina.repository;

import com.example.oficinasabatina.entity.OficinaSabatina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OficinaSabatinaRepository extends JpaRepository<OficinaSabatina, Long> {
}

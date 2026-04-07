package com.mt.chamados.Repository;

import com.mt.chamados.Entity.ChamadosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChamadosRepository extends JpaRepository<ChamadosEntity, Long> {
}

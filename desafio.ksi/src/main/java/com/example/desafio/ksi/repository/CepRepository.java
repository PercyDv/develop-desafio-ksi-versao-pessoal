package com.example.desafio.ksi.repository;

import com.example.desafio.ksi.model.CepEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CepRepository extends JpaRepository<CepEntity, Long> {

	Optional<CepEntity> findByCep(String cep);

	boolean existsByCep(String cep);
}

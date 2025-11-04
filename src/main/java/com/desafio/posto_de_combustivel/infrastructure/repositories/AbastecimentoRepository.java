package com.desafio.posto_de_combustivel.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.desafio.posto_de_combustivel.infrastructure.entities.Abastecimento;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Integer>{
	

}

package com.lucasdias.aprendendospring.infrastructure.repository;

import com.lucasdias.aprendendospring.infrastructure.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco ,Long> {
}

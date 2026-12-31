package com.example.padroes_projeto_spring.repository;

import com.example.padroes_projeto_spring.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}

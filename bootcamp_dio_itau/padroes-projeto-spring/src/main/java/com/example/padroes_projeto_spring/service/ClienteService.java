package com.example.padroes_projeto_spring.service;

import com.example.padroes_projeto_spring.model.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> buscarTodos();
    Cliente buscarPorId(Long id);
    void inserir(Cliente cliente);
    void atualizar(Long id, Cliente cliente);
    void deletar(Long id);
}

package com.example.padroes_projeto_spring.service.impl;

import com.example.padroes_projeto_spring.model.Cliente;
import com.example.padroes_projeto_spring.model.Endereco;
import com.example.padroes_projeto_spring.repository.ClienteRepository;
import com.example.padroes_projeto_spring.repository.EnderecoRepository;
import com.example.padroes_projeto_spring.service.ClienteService;
import com.example.padroes_projeto_spring.service.ViaCepService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ClienteServiceImpl implements ClienteService {


    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final ViaCepService viaCepService;


    public ClienteServiceImpl(ClienteRepository clienteRepository, EnderecoRepository enderecoRepository, ViaCepService viaCepService) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.viaCepService = viaCepService;
    }

    @Override
    public List<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    @Override
    public void inserir(Cliente cliente) {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco=this.enderecoRepository.findById(cep).orElseGet(() -> {;
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente.setEndereco(endereco);
        clienteRepository.save(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
        Cliente cliente1=this.buscarPorId(id);
        cliente1.setNome(cliente.getNome());
        String cep= cliente.getEndereco().getCep();
        Endereco endereco=this.enderecoRepository.findById(cep).orElseGet(() -> {;
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente1.setEndereco(endereco);
        clienteRepository.save(cliente1);
    }

    @Override
    public void deletar(Long id) {
        this.clienteRepository.deleteById(id);
    }
}

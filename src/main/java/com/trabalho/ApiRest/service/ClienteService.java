package com.trabalho.ApiRest.service;

import com.trabalho.ApiRest.model.Cliente;
import com.trabalho.ApiRest.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public void deletar(Long id) {

        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado!");
        }

        clienteRepository.deleteById(id);
    }
}

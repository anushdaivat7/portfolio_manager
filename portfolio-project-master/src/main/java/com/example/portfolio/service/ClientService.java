package com.example.portfolio.service;

import com.example.portfolio.dto.ClientDTO;
import com.example.portfolio.model.Client;
import com.example.portfolio.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public Client create(ClientDTO dto) {
        Client c = new Client();
        c.setName(dto.name);
        c.setRelationship(dto.relationship);
        return repo.save(c);
    }

    public List<Client> getAllClients() {
        return repo.findAll();
    }

    public Client getClientById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}



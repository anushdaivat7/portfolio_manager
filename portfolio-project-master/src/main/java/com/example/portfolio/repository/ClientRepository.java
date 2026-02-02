package com.example.portfolio.repository;

import com.example.portfolio.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client,Long>{


}
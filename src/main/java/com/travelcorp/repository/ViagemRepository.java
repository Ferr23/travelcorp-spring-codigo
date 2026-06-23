package com.travelcorp.repository;

import com.travelcorp.entity.StatusViagem;
import com.travelcorp.entity.Viagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ViagemRepository extends JpaRepository<Viagem, Long> {

    List<Viagem> findByStatus(StatusViagem status);
}

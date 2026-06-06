package com.barbearia.repository;

import com.barbearia.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    // Busca agendamentos por data
    List<Agendamento> findByData(LocalDate data);

    // Busca agendamentos por status
    List<Agendamento> findByStatus(Agendamento.Status status);

    // Busca por data e horário (para verificar conflito)
    boolean existsByDataAndHorario(LocalDate data, String horario);

    // Busca por nome do cliente
    List<Agendamento> findByNomeContainingIgnoreCase(String nome);
}

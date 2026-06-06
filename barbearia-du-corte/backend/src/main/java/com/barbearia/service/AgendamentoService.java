package com.barbearia.service;

import com.barbearia.model.Agendamento;
import com.barbearia.repository.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository repository;

    // Listar todos
    public List<Agendamento> listarTodos() {
        return repository.findAll();
    }

    // Buscar por ID
    public Optional<Agendamento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Criar novo agendamento
    public Agendamento criar(Agendamento agendamento) {
        // Verifica se horário já está ocupado
        if (repository.existsByDataAndHorario(agendamento.getData(), agendamento.getHorario())) {
            throw new RuntimeException("Horário " + agendamento.getHorario() +
                    " do dia " + agendamento.getData() + " já está reservado.");
        }
        agendamento.setStatus(Agendamento.Status.PENDENTE);
        return repository.save(agendamento);
    }

    // Atualizar status
    public Agendamento atualizarStatus(Long id, Agendamento.Status status) {
        Agendamento ag = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado: " + id));
        ag.setStatus(status);
        return repository.save(ag);
    }

    // Deletar
    public void deletar(Long id) {
        repository.deleteById(id);
    }

    // Buscar por data
    public List<Agendamento> buscarPorData(LocalDate data) {
        return repository.findByData(data);
    }

    // Buscar pendentes
    public List<Agendamento> listarPendentes() {
        return repository.findByStatus(Agendamento.Status.PENDENTE);
    }
}

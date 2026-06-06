package com.barbearia;

import com.barbearia.model.Agendamento;
import com.barbearia.repository.AgendamentoRepository;
import com.barbearia.service.AgendamentoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AgendamentoServiceTest {

    @Autowired
    private AgendamentoService service;

    @Autowired
    private AgendamentoRepository repository;

    @Test
    void deveCriarAgendamentoComSucesso() {
        Agendamento ag = new Agendamento();
        ag.setNome("João Teste");
        ag.setTelefone("34 99999-0000");
        ag.setServico("Corte de cabelo");
        ag.setData(LocalDate.of(2025, 12, 20));
        ag.setHorario("10:00");

        Agendamento salvo = service.criar(ag);

        assertNotNull(salvo.getId());
        assertEquals(Agendamento.Status.PENDENTE, salvo.getStatus());
    }

    @Test
    void deveImpedirHorarioDuplicado() {
        Agendamento ag1 = new Agendamento();
        ag1.setNome("Cliente 1");
        ag1.setTelefone("34 99999-1111");
        ag1.setServico("Barba");
        ag1.setData(LocalDate.of(2025, 12, 21));
        ag1.setHorario("09:00");
        service.criar(ag1);

        Agendamento ag2 = new Agendamento();
        ag2.setNome("Cliente 2");
        ag2.setTelefone("34 99999-2222");
        ag2.setServico("Corte de cabelo");
        ag2.setData(LocalDate.of(2025, 12, 21));
        ag2.setHorario("09:00");

        assertThrows(RuntimeException.class, () -> service.criar(ag2));
    }

    @Test
    void deveListarTodosAgendamentos() {
        assertNotNull(service.listarTodos());
    }
}

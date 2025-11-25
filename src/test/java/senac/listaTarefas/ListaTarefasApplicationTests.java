package senac.listaTarefas;

import org.junit.jupiter.api.Test; 

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import senac.listaTarefas.model.Tarefa;
import senac.listaTarefas.repository.TarefaRepository;
import senac.listaTarefas.service.TarefaService;

@SpringBootTest
@AutoConfigureMockMvc
public class ListaTarefasApplicationTests {
    @Autowired
    private TarefaService tarefaService;

    @MockBean
    private TarefaRepository tarefaRepository;

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void criarTarefa() { 
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo("Teste Simples");

        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        Tarefa salva = tarefaService.criarTarefa(tarefa);

        assertEquals("Teste Simples", salva.getTitulo());
    }

    @Test
    public void responderHello() throws Exception { 
        mockMvc.perform(get("/tarefas/hello"))
               .andExpect(status().isOk())
               .andExpect(content().string("Ola, API de tarefas"));
    }


    @Test
    void listarTodasAsTarefas() {
        Tarefa t1 = new Tarefa(); t1.setTitulo("Estudar");
        Tarefa t2 = new Tarefa(); t2.setTitulo("Dormir");
        List<Tarefa> listaFalsa = Arrays.asList(t1, t2);

        when(tarefaRepository.findAll()).thenReturn(listaFalsa);

        List<Tarefa> resultado = tarefaService.listarTodasTarefas();


        assertEquals(2, resultado.size()); 
        assertEquals("Estudar", resultado.get(0).getTitulo());
    }

    @Test
    void deletarTarefa() {

        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));

        tarefaService.deletarTarefa(1L);

        verify(tarefaRepository, times(1)).delete(tarefa);
    }
}
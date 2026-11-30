import static org.junit.Assert.*;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;

/**
 * Testes da classe Tarefa.
 *é a entidade central do sistema. Se a validação falhar,
 * entram dados inválidos; se estaAtrasada() errar, o usuário
 * recebe uma visão falsa das tarefas.
 */
public class TarefaTest {
    private static final LocalDate HOJE = LocalDate.of(2026, 11, 20);

    private Tarefa tarefa;

    @Before
    public void criarTarefa() {
        tarefa = new Tarefa(1, "Estudar", HOJE, Prioridade.ALTA,
                Recorrencia.NENHUMA);
    }

    @Test
    public void criarGuardaOsDadosEComecaPendente() {
        assertEquals(1, tarefa.getId());
        assertEquals("Estudar", tarefa.getTitulo());
        assertEquals(HOJE, tarefa.getPrazo());
        assertEquals(Prioridade.ALTA, tarefa.getPrioridade());
        assertEquals("Pendente", tarefa.getStatus());
    }

    @Test(expected = IllegalArgumentException.class)
    public void tituloVazioLancaErro() {
        new Tarefa(1, "   ", HOJE, Prioridade.BAIXA, Recorrencia.NENHUMA);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tituloCom101CaracteresLancaErro() {
        new Tarefa(1, "a".repeat(101), HOJE, Prioridade.BAIXA, Recorrencia.NENHUMA);
    }

    @Test(expected = IllegalArgumentException.class)
    public void prazoNuloLancaErro() {
        new Tarefa(1, "Estudar", null, Prioridade.BAIXA, Recorrencia.NENHUMA);
    }

    @Test
    public void tarefaPendenteComPrazoVencidoEstaAtrasada() {
        assertTrue(tarefa.estaAtrasada(HOJE.plusDays(1)));
    }

    @Test
    public void tarefaQueVenceHojeNaoEstaAtrasada() {
        assertFalse(tarefa.estaAtrasada(HOJE));
    }

    @Test
    public void tarefaConcluidaNuncaEstaAtrasada() {
        tarefa.concluir();
        assertFalse(tarefa.estaAtrasada(HOJE.plusDays(10)));
    }

    @Test
    public void proximaOcorrenciaMantemDadosEMudaPrazo() {
        Tarefa semanal = new Tarefa(1, "Treino", HOJE, Prioridade.MEDIA,
                Recorrencia.SEMANAL);

        Tarefa proxima = semanal.criarProximaOcorrencia(2);

        assertEquals(2, proxima.getId());
        assertEquals("Treino", proxima.getTitulo());
        assertEquals(Prioridade.MEDIA, proxima.getPrioridade());
        assertEquals(Recorrencia.SEMANAL, proxima.getRecorrencia());
        assertEquals(HOJE.plusWeeks(1), proxima.getPrazo());
        assertEquals("Pendente", proxima.getStatus());
    }

    @Test
    public void tarefaSemRecorrenciaNaoTemProximaOcorrencia() {
        assertNull(tarefa.criarProximaOcorrencia(2));
    }

    @Test
    public void recorrenciaSomaUmDiaUmaSemanaOuUmMes() {
        assertEquals(LocalDate.of(2026, 11, 21), Recorrencia.DIARIA.proximaData(HOJE));
        assertEquals(LocalDate.of(2026, 11, 27), Recorrencia.SEMANAL.proximaData(HOJE));
        assertEquals(LocalDate.of(2026, 12, 20), Recorrencia.MENSAL.proximaData(HOJE));
    }
}

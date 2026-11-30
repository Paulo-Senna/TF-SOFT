import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// lista de tarefas, com as operações sobre ela.
public class GerenciadorTarefas {

    //PS- ordem padrão: prazo mais próximo primeiro; no mesmo dia, maior prioridade primeiro
    private static final Comparator<Tarefa> ORDEM =
            Comparator.comparing(Tarefa::getPrazo)
                      .thenComparing(Tarefa::getPrioridade, Comparator.reverseOrder());

    private final List<Tarefa> tarefas = new ArrayList<>();
    private int proximoId = 1;

    // ------------------------------------------------------------ cadastro
    public Tarefa adicionar(String titulo, LocalDate prazo,
                            Prioridade prioridade, Recorrencia recorrencia) {
        Tarefa tarefa = new Tarefa(proximoId, titulo, prazo, prioridade, recorrencia);
        tarefas.add(tarefa);
        proximoId++;
        return tarefa;
    }

    public Tarefa buscar(int id) {
        for (Tarefa t : tarefas) {
            if (t.getId() == id) {
                return t;
            }
        }
        throw new IllegalArgumentException("Tarefa " + id + " não encontrada.");
    }

    public void remover(int id) {
        tarefas.remove(buscar(id));
    }

    // ------------------------------------------------------------ consultas
    public List<Tarefa> listar() {
        List<Tarefa> copia = new ArrayList<>(tarefas);
        copia.sort(ORDEM);
        return copia;
    }

    public List<Tarefa> listarAtrasadas(LocalDate hoje) {
        return listar().stream().filter(t -> t.estaAtrasada(hoje)).collect(Collectors.toList());
    }

    // ------------------------------------------------------------ status
    /**
     * Conclui a tarefa. Se ela for recorrente, cria automaticamente a próxima ocorrência e a retorna; 
     * senao return null;
     */
    
    public Tarefa concluir(int id) {
        Tarefa tarefa = buscar(id);
        tarefa.concluir();
        Tarefa proxima = tarefa.criarProximaOcorrencia(proximoId);
        if (proxima != null) {
            tarefas.add(proxima);
            proximoId++;
        }
        return proxima;
    }
}

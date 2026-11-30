import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//uma atividade da rotina do usuário
public class Tarefa {
    public static final int TAMANHO_MAX_TITULO = 100;

    private final int id;
    private String titulo;
    private LocalDate prazo;
    private Prioridade prioridade;
    private final Recorrencia recorrencia;
    private EstadoTarefa estado;

    public Tarefa(int id, String titulo, LocalDate prazo,
                  Prioridade prioridade, Recorrencia recorrencia) {
        validar(titulo, prazo, prioridade);
        if (recorrencia == null) {
            throw new IllegalArgumentException("A recorrência é obrigatória.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.recorrencia = recorrencia;
        this.estado = new Pendente();
    }




    // ------------------------------------------------------------ status
    public void concluir() {
        estado.concluir(this);
    }

    public String getStatus() {
        return estado.getNome();
    }

    public boolean estaConcluida() {
        return estado instanceof Concluida;
    }

    // chamado pelos objetos de estado (padrão State)
    void setEstado(EstadoTarefa novoEstado) {
        this.estado = novoEstado;
    }




    // ------------------------------------------------------------ regras
    //atrasada = prazo já passou e a tarefa ainda não foi concluída
    public boolean estaAtrasada(LocalDate hoje) {
        return !estaConcluida() && prazo.isBefore(hoje);
    }



    /**PS-
     * Para tarefas recorrentes, cria a próxima ocorrência (mesmos dados,
     * novo prazo, status pendente). Retorna null se não se repete.
     */
    public Tarefa criarProximaOcorrencia(int novoId) {
        if (recorrencia == Recorrencia.NENHUMA) {
            return null;
        }
        return new Tarefa(novoId, titulo, recorrencia.proximaData(prazo),
                prioridade, recorrencia);
    }

    private static void validar(String titulo, LocalDate prazo, Prioridade prioridade) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        if (titulo.trim().length() > TAMANHO_MAX_TITULO) {
            throw new IllegalArgumentException(
                    "O título deve ter no máximo " + TAMANHO_MAX_TITULO + " caracteres.");
        }
        if (prazo == null) {
            throw new IllegalArgumentException("O prazo é obrigatório.");
        }
        if (prioridade == null) {
            throw new IllegalArgumentException("A prioridade é obrigatória.");
        }




    }



    

    // ------------------------------------------------------------ getters
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public LocalDate getPrazo() { return prazo; }
    public Prioridade getPrioridade() { return prioridade; }
    public Recorrencia getRecorrencia() { return recorrencia; }

    @Override
    public String toString() {
        return String.format("#%d %s | prazo %s | %s | %s%s", id, titulo,
                prazo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                prioridade, getStatus(),
                recorrencia == Recorrencia.NENHUMA ? "" : " | repete: " + recorrencia);
    }
}

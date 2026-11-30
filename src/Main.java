import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Telas do Gerenciador de Rotina. Cada tela é um método.
 */


public class Main {
    private static final GerenciadorTarefas gerenciador = new GerenciadorTarefas();
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        carregarExemplos();
        avisarAtrasadas();
        while (true) {
            System.out.println("\n=== GERENCIADOR DE ROTINA ===");
            System.out.println("1) Nova tarefa      2) Listar tarefas   3) Concluir tarefa");
            System.out.println("4) Remover tarefa   5) Ver atrasadas    0) Sair");
            String opcao = ler("Opção: ");
            try {
                switch (opcao) {
                    case "1": novaTarefa(); break;
                    case "2": mostrar(gerenciador.listar()); break;
                    case "3": concluir(); break;
                    case "4": gerenciador.remover(lerId()); System.out.println("Tarefa removida."); break;
                    case "5": mostrar(gerenciador.listarAtrasadas(LocalDate.now())); break;
                    case "0": System.out.println("Até logo!"); return;
                    default: System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }



    // ============================================================ início
    // tarefas de exemplo para a demonstração, com prazos a partir de hoje
    private static void carregarExemplos() {
        LocalDate hoje = LocalDate.now();
        gerenciador.adicionar("Pagar conta de luz", hoje.minusDays(3), Prioridade.ALTA, Recorrencia.MENSAL);
        gerenciador.adicionar("Estudar para a prova de SOFT", hoje.plusDays(2), Prioridade.MEDIA, Recorrencia.DIARIA);
        gerenciador.adicionar("Levar o filho ao médico", hoje.plusDays(5), Prioridade.BAIXA, Recorrencia.NENHUMA);
    }

    // ao abrir, avisa se tem tarefa atrasada
    private static void avisarAtrasadas() {
        List<Tarefa> atrasadas = gerenciador.listarAtrasadas(LocalDate.now());
        if (!atrasadas.isEmpty()) {
            System.out.println("ATENÇÃO: você tem " + atrasadas.size() + " tarefa(s) atrasada(s):");
            mostrar(atrasadas);
        }
    }



    // ============================================================ ações sobre tarefas
    private static void novaTarefa() {
        String titulo = ler("Título: ");
        LocalDate prazo = converterData(ler("Prazo (dd/mm/aaaa): "));
        Prioridade p = converter(Prioridade.class, ler("Prioridade (BAIXA, MEDIA, ALTA): "));
        Recorrencia r = converter(Recorrencia.class, ler("Repete? (NENHUMA, DIARIA, SEMANAL, MENSAL): "));
        System.out.println("Criada: " + gerenciador.adicionar(titulo, prazo, p, r));
    }

    private static void concluir() {
        Tarefa proxima = gerenciador.concluir(lerId());
        System.out.println("Tarefa concluída.");
        if (proxima != null) {
            System.out.println("Próxima ocorrência criada: " + proxima);
        }
    }

    // mostra as tarefas, uma por linha, com aviso nas atrasadas
    private static void mostrar(List<Tarefa> lista) {
        if (lista.isEmpty()) {
            System.out.println("(nenhuma tarefa)");
        }
        for (Tarefa t : lista) {
            System.out.println(t + (t.estaAtrasada(LocalDate.now()) ? "   << ATRASADA" : ""));
        }
    }



    // ============================================================ leitura do teclado
    private static String ler(String mensagem) {
        System.out.print(mensagem);
        return in.hasNextLine() ? in.nextLine().trim() : "0"; // sem entrada: sai do programa
    }

    private static int lerId() {
        try {
            return Integer.parseInt(ler("Id da tarefa: "));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Id inválido.");
        }
    }

    private static LocalDate converterData(String texto) {
        try {
            return LocalDate.parse(texto, DATA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use dd/mm/aaaa.");
        }
    }

    // converte o texto digitado em uma opção do enum (ex.: "alta" vira Prioridade.ALTA)
    private static <E extends Enum<E>> E converter(Class<E> tipo, String texto) {
        try {
            return Enum.valueOf(tipo, texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Opção inválida: '" + texto + "'.");
        }
    }
}

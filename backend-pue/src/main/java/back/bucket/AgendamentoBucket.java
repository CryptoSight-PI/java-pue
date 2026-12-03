
package back.bucket;

import org.springframework.stereotype.Component;

import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.*;

@Component
public class AgendamentoBucket {

    private final ScheduledExecutorService agendador =
            Executors.newScheduledThreadPool(2);

    private final ConcurrentHashMap<Integer, ScheduledFuture<?>> tarefas =
            new ConcurrentHashMap<>();

    public synchronized List<String> iniciar(
            Integer idEmpresa,
            PercorrerBucket percorrer,
            String caminhoEmpresa
    ) throws SQLException {

        ScheduledFuture<?> tarefaExistente = tarefas.get(idEmpresa);

        if (tarefaExistente != null && !tarefaExistente.isCancelled()) {
            tarefaExistente.cancel(false);
        }

        // Primeira consulta acontece imediatamente
        List<String> maquinas = percorrer.percorrer(caminhoEmpresa);

        // Próximas consultas acontecem a cada 1 minuto
        ScheduledFuture<?> tarefa = agendador.scheduleAtFixedRate(() -> {
            try {
                System.out.println("Atualizando bucket da empresa: " + idEmpresa);

                percorrer.percorrer(caminhoEmpresa);

            } catch (Exception e) {
                System.out.println("Erro ao consultar bucket:");
                e.printStackTrace();
            }

        }, 1, 1, TimeUnit.MINUTES);

        tarefas.put(idEmpresa, tarefa);

        return maquinas;
    }

    public synchronized void parar(Integer idEmpresa) {

        ScheduledFuture<?> tarefa = tarefas.remove(idEmpresa);

        if (tarefa != null) {
            tarefa.cancel(false);
            System.out.println("Agendamento encerrado para empresa: " + idEmpresa);
        }
    }
}

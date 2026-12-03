
package back.controllers;

import back.banco.NomeporId;
import back.bucket.Caminho;
import back.bucket.ConexaoBucket;
import back.bucket.PercorrerBucket;
import back.bucket.AgendamentoBucket;
import back.model.Empresa;

import org.springframework.web.bind.annotation.*;
import software.amazon.awssdk.services.s3.S3Client;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3333")
@RestController
@RequestMapping("/empresa")
public class EmpresaController {

    private final AgendamentoBucket agendamentoBucket;

    public EmpresaController(AgendamentoBucket agendamentoBucket) {
        this.agendamentoBucket = agendamentoBucket;
    }

    @PostMapping
    public List<String> receberEmpresa(
            @RequestBody Empresa empresa
    ) throws SQLException {

        Integer empresaId = empresa.getEmpresaId();

        String nomeEmpresa =
                new NomeporId().buscarNomeEmpresa(empresaId);

        if (nomeEmpresa == null) {
            return new ArrayList<>();
        }

        String caminho =
                new Caminho().montarCaminho(empresaId, nomeEmpresa);

        System.out.println("Caminho do bucket: " + caminho);

        S3Client s3 = ConexaoBucket.conectar();

        String nomeBucket = System.getenv("BUCKET_GOLD");

        PercorrerBucket percorrer =
                new PercorrerBucket(s3, nomeBucket);

        return agendamentoBucket.iniciar(
                empresaId,
                percorrer,
                caminho
        );
    }

    @PostMapping("/parar")
    public void pararConsulta(@RequestParam Integer idEmpresa) {
        agendamentoBucket.parar(idEmpresa);
    }
}

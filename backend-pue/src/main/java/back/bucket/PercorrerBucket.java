
package back.bucket;

import back.banco.BuscarIdsPorMac;
import back.banco.SalvarEnergiaPue;
import back.model.IdsMaquinaFarm;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PercorrerBucket {

    private S3Client s3;
    private String nomeBucket;

    public PercorrerBucket(S3Client s3, String nomeBucket) {
        this.s3 = s3;
        this.nomeBucket = nomeBucket;
    }

    public List<String> percorrer(String caminhoEmpresa) throws SQLException {

        List<String> maquinas = new ArrayList<>();
        SalvarEnergiaPue salvar = new SalvarEnergiaPue();
        BuscarIdsPorMac buscarIdsmac = new BuscarIdsPorMac();

        // Buscar as farms dentro do caminho da empresa
        ListObjectsV2Request requisicaoFarms = ListObjectsV2Request.builder()
                .bucket(nomeBucket)
                .prefix(caminhoEmpresa + "/")
                .delimiter("/")
                .build();

        System.out.println("CONEXÃO COM S3 REALIZADA!");
        System.out.println("CAMINHO CONSULTADO: " + caminhoEmpresa);

        ListObjectsV2Request teste = ListObjectsV2Request.builder()
                .bucket(nomeBucket)
                .prefix("1/CryptoSight/financeiro/")
                .build();

        System.out.println("PROCURANDO EM: 1/CryptoSight/financeiro/");

        for (ListObjectsV2Response resposta :
                s3.listObjectsV2Paginator(teste)) {

            for (S3Object objeto : resposta.contents()) {
                System.out.println("ARQUIVO: " + objeto.key());
            }
        }

        for (ListObjectsV2Response resposta :
                s3.listObjectsV2Paginator(requisicaoFarms)) {

            System.out.println("PASTAS ENCONTRADAS: " + resposta.commonPrefixes());
        }

        // Percorrer todas as páginas de farms
        for (ListObjectsV2Response respostaFarms :
                s3.listObjectsV2Paginator(requisicaoFarms)) {

            for (CommonPrefix prefixoFarm : respostaFarms.commonPrefixes()) {

                String caminhoFarm = prefixoFarm.prefix();

                System.out.println("Farm encontrada: " + caminhoFarm);

                // Buscar as máquinas dentro da farm atual
                ListObjectsV2Request requisicaoMaquinas = ListObjectsV2Request.builder()
                        .bucket(nomeBucket)
                        .prefix(caminhoFarm)
                        .delimiter("/")
                        .build();

                // Percorrer todas as páginas de máquinas
                for (ListObjectsV2Response respostaMaquinas :
                        s3.listObjectsV2Paginator(requisicaoMaquinas)) {

                    for (CommonPrefix prefixoMaquina : respostaMaquinas.commonPrefixes()) {

                        String caminhoMaquina = prefixoMaquina.prefix();

                        System.out.println("Máquina encontrada: " + caminhoMaquina);

                        maquinas.add(caminhoMaquina);

                        // Soma e MAC da máquina atual
                        double somaCpuMaquina = 0;
                        String enderecoMac = "";

                        LeitorJson leitor = new LeitorJson();

                        // Buscar todos os arquivos da máquina
                        ListObjectsV2Request requisicaoArquivos = ListObjectsV2Request.builder()
                                .bucket(nomeBucket)
                                .prefix(caminhoMaquina)
                                .build();

                        // Percorrer todas as páginas de arquivos
                        for (ListObjectsV2Response respostaArquivos :
                                s3.listObjectsV2Paginator(requisicaoArquivos)) {

                            for (S3Object arquivo : respostaArquivos.contents()) {

                                String nomeArquivo = arquivo.key();

                                if (nomeArquivo.endsWith(".json")) {

                                    String conteudo = s3.getObjectAsBytes(
                                            GetObjectRequest.builder()
                                                    .bucket(nomeBucket)
                                                    .key(nomeArquivo)
                                                    .build()
                                    ).asUtf8String();

                                    // Acumular a CPU de todos os JSONs
                                    somaCpuMaquina += leitor.somarCpu(conteudo);

                                    // Obter o MAC da máquina
                                    if (enderecoMac.isEmpty()) {
                                        enderecoMac = leitor.obterMac(conteudo);
                                    }

                                    System.out.println("JSON encontrado: " + nomeArquivo);
                                }
                            }
                        }

                        // Exibir o resultado da máquina depois de ler todos os JSONs
                        System.out.println("MAC: " + enderecoMac);
                        System.out.println("Soma da máquina: " + somaCpuMaquina);

                        if (!enderecoMac.isEmpty()) {

                            IdsMaquinaFarm ids =
                                    buscarIdsmac.buscarIdsPorMac(enderecoMac);

                            if (ids != null) {

                                System.out.println("ID da máquina: " + ids.getIdMaquina());
                                System.out.println("ID da farm: " + ids.getIdFarm());

                                salvar.salvarEnergia(
                                        ids.getIdMaquina(),
                                        enderecoMac,
                                        somaCpuMaquina
                                );

                            } else {
                                System.out.println("Maquina não encontrada no banco");
                            }

                        } else {
                            System.out.println("Não foi possível encontrar MAC");
                        }
                    }
                }
            }
        }

        return maquinas;
    }
}

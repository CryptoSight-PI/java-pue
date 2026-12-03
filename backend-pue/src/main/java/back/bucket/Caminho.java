package back.bucket;
import java.time.LocalDate;

public class Caminho {

   public String montarCaminho(Integer idEmpresa, String nomeEmpresa) {
        LocalDate dataAtual = LocalDate.now();
<<<<<<< Updated upstream
        
        return idEmpresa + "/" + nomeEmpresa + "/financeiro/" + String.format("%d/%02d/%02d", dataAtual.getYear(), dataAtual.getMonthValue(), dataAtual.getDayOfMonth());
}
=======
        int ano = dataAtual.getYear();
        int mes = dataAtual.getMonthValue();
        int dia = dataAtual.getDayOfMonth();
        String diaFormatado = String.format("%02d", dia);

        String caminho = idEmpresa + "/" + nomeEmpresa + "/financeiro/" + ano + "/" + mes + "/" + diaFormatado;

        return caminho;

    }
>>>>>>> Stashed changes




}

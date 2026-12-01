package back.bucket;
import java.time.LocalDate;

public class Caminho {

   public String montarCaminho(Integer idEmpresa, String nomeEmpresa) {
        LocalDate dataAtual = LocalDate.now();
        
        return idEmpresa + "/" + nomeEmpresa + "/financeiro/" + String.format("%d/%02d/%02d", dataAtual.getYear(), dataAtual.getMonthValue(), dataAtual.getDayOfMonth());
}




}

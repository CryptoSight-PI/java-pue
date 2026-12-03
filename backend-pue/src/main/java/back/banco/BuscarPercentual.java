package back.banco;

import java.util.Random;

public class BuscarPercentual {

    public double buscar(int idEmpresa) {
        Random aleatorio = new Random();

        return (aleatorio.nextInt(11) + 60) / 100.0;
    }
}

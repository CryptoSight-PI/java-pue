
package back.model;

public class EnergiaMaquina {

    private Integer idMaquina;
    private Double somaEnergia;
    private String horaRegistro;
    private Double pueIndividual;

    public EnergiaMaquina(Integer idMaquina,
                          Double somaEnergia, String horaRegistro,
                          Double pueIndividual) {

        this.idMaquina = idMaquina;
        this.somaEnergia = somaEnergia;
        this.horaRegistro = horaRegistro;
        this.pueIndividual = pueIndividual;
    }

    public Integer getIdMaquina() {
        return idMaquina;
    }


    public Double getSomaEnergia() {
        return somaEnergia;
    }

    public String getHoraRegistro() {
        return horaRegistro;
    }

    public Double getPueIndividual() { return pueIndividual;}
}

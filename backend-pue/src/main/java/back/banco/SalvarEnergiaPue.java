package back.banco;

import java.sql.*;
import java.time.LocalDateTime;

public class SalvarEnergiaPue {

    public void salvarEnergia(Integer idMaquina, Double somaEnergia) throws SQLException {

        String sql = "INSERT INTO energia_pue " +
                "(id_maquina, soma_energia, hora_registro) " +
                "VALUES (?, ?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, idMaquina);
            comando.setDouble(2, somaEnergia);
            comando.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));

            comando.executeUpdate();

            System.out.println("Energia salva no banco!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
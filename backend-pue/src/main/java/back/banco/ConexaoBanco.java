package back.banco;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco  {

    public static Connection conectar() {

        String url = "jdbc:mysql://localhost:3306/cryptosight";
        String usuario = "aluno";
        String senha = "sptech";

        try {

            Connection conexao = DriverManager.getConnection(
                    url, usuario, senha
            );

            System.out.println("Conectado!");

            return conexao;

        } catch (SQLException erro) {

            System.out.println(erro.getMessage());

            return null;
        }
    }
}

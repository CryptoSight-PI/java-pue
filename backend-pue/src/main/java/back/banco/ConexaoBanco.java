package back.banco;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco  {

    public static Connection conectar() {

        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        try {
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conectado!");
            return conexao;

        } catch (SQLException erro) {
            System.out.println(erro.getMessage());
            return null;
        }
    }
}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {

    public Connection connectDB() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/uc11?useSSL=false&allowPublicKeyRetrieval=true";
            String usuario = "root";
            String senha = "Minhamaee10";
            conn = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conectado com sucesso ao banco uc11");
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException(
                "Erro ao conectar ao banco de dados: " + e.getMessage()
            );
        }
    }
}
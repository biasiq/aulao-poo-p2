import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
    private String usuario = "<usuario>";
    private String senha = "<senha>";
    private String host = "<host>";
    private String porta = "<host>";
    private String bd = "<nome_do_bd>";

    public Connection obtemConexao() {
        try {
            Connection c = DriverManager.getConnection(
                    "jdbc:mysql://" + host + ":" + porta + "/" + bd,
                    usuario,
                    senha);
            return c;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

package antonys;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao
{
    // Parâmetros de acesso ao banco de dados
    private static final String ENDERECO = "jdbc:mysql://bd_savir.mysql.dbaas.com.br:3306/bd_savir?useSSL=false&serverTimezone=America/Fortaleza";
    private static final String USUARIO  = "bd_savir";
    private static final String SENHA    = "B@nc0D@d0s";

    // Abre e retorna uma conexão com o banco
    public static Connection abrir() throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(ENDERECO, USUARIO, SENHA);
    }

    // Verifica rapidamente se o banco está acessível
    public static boolean verificarConexao()
    {
        try (Connection c = abrir())
        {
            return c != null && !c.isClosed();
        }
        catch (Exception ex)
        {
            System.err.println("[Conexao] Falha ao conectar: " + ex.getMessage());
            return false;
        }
    }
}

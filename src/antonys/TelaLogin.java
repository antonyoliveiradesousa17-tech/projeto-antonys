package antonys;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class TelaLogin extends JDialog
{
    private JTextField     campoLogin;
    private JPasswordField campoSenha;
    private boolean        loginOk  = false;
    private String         nomeUsuario;

    public TelaLogin(Frame janelaPai)
    {
        super(janelaPai, "Autenticação", true);

        // Painel principal com padding
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(new EmptyBorder(20, 30, 20, 30));
        painel.setBackground(new Color(245, 245, 250));
        setContentPane(painel);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill   = GridBagConstraints.HORIZONTAL;

        // Título interno
        JLabel titulo = new JLabel("Acesso ao Sistema", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        titulo.setForeground(new Color(50, 50, 120));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        painel.add(titulo, c);

        c.gridwidth = 1;

        // Campo login
        c.gridx = 0; c.gridy = 1;
        painel.add(new JLabel("Login:"), c);

        c.gridx = 1;
        campoLogin = new JTextField(16);
        painel.add(campoLogin, c);

        // Campo senha
        c.gridx = 0; c.gridy = 2;
        painel.add(new JLabel("Senha:"), c);

        c.gridx = 1;
        campoSenha = new JPasswordField(16);
        painel.add(campoSenha, c);

        // Botões
        JButton btnAcessar  = new JButton("Acessar");
        JButton btnVoltar   = new JButton("Voltar");

        btnAcessar.setBackground(new Color(60, 100, 200));
        btnAcessar.setForeground(Color.WHITE);
        btnAcessar.setFocusPainted(false);
        btnAcessar.setPreferredSize(new Dimension(110, 32));

        btnVoltar.setPreferredSize(new Dimension(110, 32));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        painelBotoes.setOpaque(false);
        painelBotoes.add(btnAcessar);
        painelBotoes.add(btnVoltar);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        c.insets = new Insets(14, 6, 6, 6);
        painel.add(painelBotoes, c);

        // Ações
        btnAcessar.addActionListener(e -> validarCredenciais());
        btnVoltar.addActionListener(e -> { loginOk = false; dispose(); });
        getRootPane().setDefaultButton(btnAcessar);

        pack();
        setLocationRelativeTo(janelaPai);
        setResizable(false);
    }

    private void validarCredenciais()
    {
        String login = campoLogin.getText().trim();
        String senha = new String(campoSenha.getPassword()).trim();

        if (login.isEmpty() || senha.isEmpty())
        {
            JOptionPane.showMessageDialog(this,
                "Preencha todos os campos antes de continuar.",
                "Campos obrigatórios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!Conexao.verificarConexao())
        {
            JOptionPane.showMessageDialog(this,
                "Sem conexão com o servidor de dados.\nVerifique sua rede e tente novamente.",
                "Falha de conexão", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String consulta = "SELECT nome FROM tb_usuarios WHERE login = ? AND senha = ? LIMIT 1";

        try (
            Connection        conn = Conexao.abrir();
            PreparedStatement ps   = conn.prepareStatement(consulta);
        )
        {
            ps.setString(1, login);
            ps.setString(2, senha);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
            {
                loginOk     = true;
                nomeUsuario = rs.getString("nome");
                dispose();
            }
            else
            {
                JOptionPane.showMessageDialog(this,
                    "Credenciais inválidas. Tente novamente.",
                    "Acesso negado", JOptionPane.ERROR_MESSAGE);
                campoSenha.setText("");
                campoSenha.requestFocus();
            }
        }
        catch (Exception ex)
        {
            JOptionPane.showMessageDialog(this,
                "Erro durante a autenticação:\n" + ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isLoginOk()     { return loginOk; }
    public String  getNomeUsuario() { return nomeUsuario; }
}

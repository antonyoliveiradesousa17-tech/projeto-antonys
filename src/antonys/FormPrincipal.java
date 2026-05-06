package antonys;

import java.awt.*;
import javax.swing.*;

public class FormPrincipal extends JFrame
{
    private String sessaoAtiva = null; // null enquanto nenhum usuário estiver logado

    private final JMenuBar  barraMenu;
    private final JMenu     menuAplicacao;
    private final JMenuItem opcaoEntrar;
    private final JMenuItem opcaoSair;

    // Menus que só aparecem com sessão ativa
    private JMenu     menuAdministracao;
    private JMenuItem opcaoGerenciarUsuarios;

    public FormPrincipal()
    {
        super("antonybr Software");

        // Painel de fundo com imagem
        JPanel fundoImagem = new JPanel()
        {
            final Image logo = new ImageIcon(
                getClass().getResource("/antonys/LogoSistema.png")).getImage();

            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                g.drawImage(logo, 0, 0, getWidth(), getHeight(), this);
            }
        };

        setLayout(new BorderLayout());
        add(fundoImagem, BorderLayout.CENTER);

        // Barra de menus
        barraMenu      = new JMenuBar();
        menuAplicacao  = new JMenu("Aplicação");
        opcaoEntrar    = new JMenuItem("Entrar");
        opcaoSair      = new JMenuItem("Sair");

        menuAplicacao.add(opcaoEntrar);
        menuAplicacao.addSeparator();
        menuAplicacao.add(opcaoSair);
        barraMenu.add(menuAplicacao);
        setJMenuBar(barraMenu);

        // Ação: Entrar / Encerrar sessão
        opcaoEntrar.addActionListener(e -> {
            if (sessaoAtiva == null)
            {
                iniciarSessao();
            }
            else
            {
                int resposta = JOptionPane.showConfirmDialog(this,
                    "Encerrar a sessão de \"" + sessaoAtiva + "\"?",
                    "Encerrar sessão", JOptionPane.YES_NO_OPTION);

                if (resposta == JOptionPane.YES_OPTION)
                {
                    sessaoAtiva = null;
                    atualizarMenus();
                }
            }
        });

        // Ação: Sair do sistema
        opcaoSair.addActionListener(e -> {
            int conf = JOptionPane.showConfirmDialog(this,
                "Deseja encerrar o sistema?", "Sair", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) System.exit(0);
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        atualizarMenus();
        setVisible(true);
    }

    private void iniciarSessao()
    {
        TelaLogin tela = new TelaLogin(this);
        tela.setVisible(true);

        if (tela.isLoginOk())
        {
            sessaoAtiva = tela.getNomeUsuario();
            atualizarMenus();
            JOptionPane.showMessageDialog(this,
                "Olá, " + sessaoAtiva + "! Sessão iniciada com sucesso.",
                "Bem-vindo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void atualizarMenus()
    {
        boolean ativo = (sessaoAtiva != null);
        opcaoEntrar.setText(ativo ? "Encerrar sessão" : "Entrar");

        if (ativo)
        {
            if (menuAdministracao == null)
            {
                menuAdministracao      = new JMenu("Administração");
                opcaoGerenciarUsuarios = new JMenuItem("Gerenciar Usuários");

                opcaoGerenciarUsuarios.addActionListener(e ->
                    JOptionPane.showMessageDialog(this,
                        "Módulo de gerenciamento de usuários.",
                        "Administração", JOptionPane.INFORMATION_MESSAGE));

                menuAdministracao.add(opcaoGerenciarUsuarios);
            }

            if (!menuJaAdicionado(menuAdministracao))
                barraMenu.add(menuAdministracao);
        }
        else
        {
            if (menuJaAdicionado(menuAdministracao))
                barraMenu.remove(menuAdministracao);
        }

        barraMenu.revalidate();
        barraMenu.repaint();
    }

    private boolean menuJaAdicionado(JMenu m)
    {
        if (m == null) return false;
        for (int i = 0; i < barraMenu.getMenuCount(); i++)
            if (barraMenu.getMenu(i) == m) return true;
        return false;
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(FormPrincipal::new);
    }
}

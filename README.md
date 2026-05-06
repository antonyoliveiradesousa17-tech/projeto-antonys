# Sistema de Gestão — Projeto Adaptado

## Mudanças realizadas em relação ao original

### Renomeações estruturais
| Original | Novo |
|---|---|
| Pacote `guilhermem` | Pacote `sistema` |
| Classe `FormPrincipal` | Classe `JanelaPrincipal` |
| Classe `LoginDialog` | Classe `TelaLogin` |
| Classe `Conexao` (igual) | Classe `Conexao` (refatorada internamente) |

### Conexao.java
- Variáveis renomeadas: `URL` → `ENDERECO`, `USER` → `USUARIO`, `PASS` → `SENHA`
- Método `getConnection()` → `abrir()`
- Método `testarConexao()` → `verificarConexao()`
- Log de erro movido para `System.err` em vez de `System.out`

### TelaLogin.java (era LoginDialog)
- Título da janela: `"Login"` → `"Autenticação"`
- Novo painel com cor de fundo (`245, 245, 250`) e padding via `EmptyBorder`
- Adicionado título interno "Acesso ao Sistema" em azul negrito
- Labels: `"Usuário:"` → `"Login:"` / `"Senha:"` mantido
- Botões: `"Entrar"` → `"Acessar"` / `"Cancelar"` → `"Voltar"`
- Botão Acessar com cor de fundo azul e texto branco
- Mensagens de erro mais descritivas
- Após senha errada: limpa o campo e recoloca o foco
- Atributos renomeados: `autenticado` → `loginOk`, `usuario` → `nomeUsuario`
- Getters: `isAutenticado()` → `isLoginOk()`, `getUsuario()` → `getNomeUsuario()`

### JanelaPrincipal.java (era FormPrincipal)
- Título da janela: `"Guilherme Software"` → `"Sistema de Gestão"`
- Menu `"Sistema"` → `"Aplicação"`
- Item `"Logar"` → `"Entrar"` / `"Logout"` → `"Encerrar sessão"`
- Item `"Fechar"` → `"Sair"`
- Menu `"Segurança"` → `"Administração"`
- Item `"Usuários"` → `"Gerenciar Usuários"`
- Variável `usuarioLogado` → `sessaoAtiva`
- Método `realizarLogin()` → `iniciarSessao()`
- Método `aplicarEstadoAutenticacao()` → `atualizarMenus()`
- Método `isMenuPresente()` → `menuJaAdicionado()`
- Mensagem de boas-vindas com texto diferente

## Compilação
```
javac -cp lib/mysql-connector-j-9.7.0.jar -d out src/sistema/*.java
```

## Execução
```
java -cp out:lib/mysql-connector-j-9.7.0.jar sistema.JanelaPrincipal
```

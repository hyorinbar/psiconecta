package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.infrastructure.util.CpfValidador;
import br.com.ifba.psiconecta.usuario.controller.ContaIController;
import br.com.ifba.psiconecta.usuario.controller.UsuarioIController;
import br.com.ifba.psiconecta.usuario.entity.Genero;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

/**
 * Tela "Minha conta": o usuário vê e edita os próprios dados, troca a senha
 * e pode excluir a conta. O CPF aparece mascarado e a senha nunca é exibida.
 */
@Component
@Lazy
public class TelaMinhaConta3 extends JFrame {

    private static final Color AZUL = new Color(38, 108, 159);
    private static final Color TURQUESA = new Color(51, 192, 199);
    private static final Color FUNDO = new Color(240, 250, 250);
    private static final Color VERMELHO = new Color(190, 60, 60);
    private static final Font FONTE = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font FONTE_NEGRITO = new Font("SansSerif", Font.BOLD, 14);
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    private final SessaoUsuario sessao;
    private final UsuarioIController usuarioController;
    private final ContaIController contaController;
    private final ApplicationContext contexto;

    private final JTextField txtNome = new JTextField();
    private final JTextField txtCpf = new JTextField();
    private final JTextField txtNascimento = new JTextField();
    private final JComboBox<Genero> cbGenero = new JComboBox<>(Genero.values());
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtLogin = new JTextField();
    private final JLabel lblCrp = new JLabel();

    // menu de onde o usuário veio, para o botão "Voltar" retornar a ele
    private Class<? extends JFrame> telaOrigem = TelaMenuPaciente.class;

    public TelaMinhaConta3(
            SessaoUsuario sessao,
            UsuarioIController usuarioController,
            ContaIController contaController,
            ApplicationContext contexto) {

        super("PsiConecta - Minha conta");
        this.sessao = sessao;
        this.usuarioController = usuarioController;
        this.contaController = contaController;
        this.contexto = contexto;

        montarTela();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(560, 680);
        setMinimumSize(new Dimension(520, 640));
        setLocationRelativeTo(null);
    }

    /** Abre a tela com os dados do usuário logado. */
    public void abrir(Class<? extends JFrame> origem) {
        this.telaOrigem = origem;
        carregarDados();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void montarTela() {
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(FUNDO);
        raiz.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JLabel titulo = new JLabel("Minha conta");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(AZUL);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 18, 0));
        raiz.add(titulo, BorderLayout.NORTH);

        raiz.add(montarFormulario(), BorderLayout.CENTER);
        raiz.add(montarBotoes(), BorderLayout.SOUTH);

        setContentPane(raiz);
    }

    private JPanel montarFormulario() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);

        txtCpf.setEditable(false);
        txtCpf.setBackground(new Color(225, 232, 235));
        txtNascimento.setToolTipText("dd/mm/aaaa");

        lblCrp.setFont(FONTE);
        lblCrp.setForeground(AZUL);

        int linha = 0;
        linha = adicionarCampo(form, linha, "Nome", txtNome);
        linha = adicionarCampo(form, linha, "CPF (não pode ser alterado)", txtCpf);
        linha = adicionarCampo(form, linha, "Data de nascimento (dd/mm/aaaa)", txtNascimento);
        linha = adicionarCampo(form, linha, "Gênero", cbGenero);
        linha = adicionarCampo(form, linha, "E-mail", txtEmail);
        linha = adicionarCampo(form, linha, "Login", txtLogin);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = linha;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(8, 0, 0, 0);
        form.add(lblCrp, c);

        // empurra tudo para o topo
        GridBagConstraints sobra = new GridBagConstraints();
        sobra.gridx = 0;
        sobra.gridy = linha + 1;
        sobra.weighty = 1;
        form.add(new JPanel(), sobra);

        return form;
    }

    private int adicionarCampo(JPanel form, int linha, String rotulo, javax.swing.JComponent campo) {
        JLabel label = new JLabel(rotulo);
        label.setFont(FONTE_NEGRITO);
        label.setForeground(AZUL);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = linha;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(8, 0, 2, 0);
        form.add(label, c);

        campo.setFont(FONTE);
        campo.setPreferredSize(new Dimension(300, 32));

        GridBagConstraints f = new GridBagConstraints();
        f.gridx = 0;
        f.gridy = linha + 1;
        f.weightx = 1;
        f.fill = GridBagConstraints.HORIZONTAL;
        form.add(campo, f);

        return linha + 2;
    }

    private JPanel montarBotoes() {
        JPanel botoes = new JPanel(new GridLayout(2, 2, 12, 12));
        botoes.setOpaque(false);
        botoes.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));

        JButton salvar = criarBotao("Salvar alterações", TURQUESA);
        JButton senha = criarBotao("Alterar senha", AZUL);
        JButton excluir = criarBotao("Excluir conta", VERMELHO);
        JButton voltar = criarBotao("Voltar", new Color(120, 140, 150));

        salvar.addActionListener(e -> salvarAlteracoes());
        senha.addActionListener(e -> alterarSenha());
        excluir.addActionListener(e -> excluirConta());
        voltar.addActionListener(e -> voltar());

        botoes.add(salvar);
        botoes.add(senha);
        botoes.add(excluir);
        botoes.add(voltar);
        return botoes;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setFont(FONTE_NEGRITO);
        botao.setForeground(Color.WHITE);
        botao.setBackground(cor);
        botao.setOpaque(true);
        botao.setBorderPainted(false);
        botao.setFocusPainted(false);
        botao.setPreferredSize(new Dimension(200, 38));
        return botao;
    }

    private void carregarDados() {
        Usuario u = sessao.getUsuario();
        if (u == null) {
            return;
        }
        txtNome.setText(u.getNome());
        txtCpf.setText(CpfValidador.mascarar(u.getCpf()));
        txtNascimento.setText(u.getDataNascimento().format(FORMATO_DATA));
        cbGenero.setSelectedItem(u.getGenero());
        txtEmail.setText(u.getEmail());
        txtLogin.setText(u.getLogin());

        if (sessao.getPsicologo() != null) {
            lblCrp.setText("CRP: " + sessao.getPsicologo().getCrp());
        } else {
            lblCrp.setText("");
        }
    }

    private void salvarAlteracoes() {
        try {
            Usuario dados = new Usuario();
            dados.setId(sessao.getUsuario().getId());
            dados.setNome(txtNome.getText());
            dados.setDataNascimento(lerData());
            dados.setGenero((Genero) cbGenero.getSelectedItem());
            dados.setEmail(txtEmail.getText());
            dados.setLogin(txtLogin.getText());

            Usuario atualizado = usuarioController.atualizar(dados);
            sessao.setUsuario(atualizado);
            carregarDados();

            JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");
        } catch (NegocioException e) {
            avisar(e.getMessage());
        }
    }

    private void alterarSenha() {
        JPasswordField atual = new JPasswordField();
        JPasswordField nova = new JPasswordField();
        JPasswordField confirma = new JPasswordField();

        Object[] campos = {
            "Senha atual:", atual,
            "Nova senha (mínimo 8 caracteres):", nova,
            "Confirme a nova senha:", confirma
        };

        int resposta = JOptionPane.showConfirmDialog(this, campos, "Alterar senha",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resposta != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String novaSenha = new String(nova.getPassword());
            if (!novaSenha.equals(new String(confirma.getPassword()))) {
                throw new NegocioException("A confirmação da nova senha não confere.");
            }
            usuarioController.alterarSenha(sessao.getUsuario().getId(),
                    new String(atual.getPassword()), novaSenha);

            JOptionPane.showMessageDialog(this, "Senha alterada com sucesso!");
        } catch (NegocioException e) {
            avisar(e.getMessage());
        }
    }

    private void excluirConta() {
        int confirma = JOptionPane.showConfirmDialog(this,
                "Excluir a conta apaga seus dados, perfis, vínculos e registros.\n"
                + "Esta ação não pode ser desfeita. Deseja continuar?",
                "Excluir conta", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirma != JOptionPane.YES_OPTION) {
            return;
        }

        JPasswordField senha = new JPasswordField();
        int resposta = JOptionPane.showConfirmDialog(this,
                new Object[]{"Digite sua senha para confirmar:", senha},
                "Confirmar exclusão", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resposta != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            contaController.excluirConta(sessao.getUsuario(), new String(senha.getPassword()));

            sessao.limpar();
            JOptionPane.showMessageDialog(this, "Conta excluída.");
            contexto.getBean(TelaLogin.class).setVisible(true);
            dispose();
        } catch (NegocioException e) {
            avisar(e.getMessage());
        }
    }

    private void voltar() {
        contexto.getBean(telaOrigem).setVisible(true);
        dispose();
    }

    private LocalDate lerData() {
        String texto = txtNascimento.getText().trim();
        if (texto.isEmpty()) {
            return null; // o Service avisa "Informe a data de nascimento."
        }
        try {
            return LocalDate.parse(texto, FORMATO_DATA);
        } catch (DateTimeParseException e) {
            throw new NegocioException("Data inválida. Use dd/mm/aaaa.");
        }
    }

    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}

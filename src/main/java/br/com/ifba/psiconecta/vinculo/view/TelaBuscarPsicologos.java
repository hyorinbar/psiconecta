
package br.com.ifba.psiconecta.vinculo.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.controller.VinculoIController;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaBuscarPsicologos extends JFrame {

    private static final Color AZUL = new Color(38, 108, 159);
    private static final Color TURQUESA = new Color(51, 192, 199);
    private static final Color FUNDO = new Color(240, 250, 250);
    private static final Color BRANCO = Color.WHITE;
    private static final Color CINZA = new Color(100, 120, 130);

    private static final Font TITULO =
            new Font("SansSerif", Font.BOLD, 25);

    private static final Font SUBTITULO =
            new Font("SansSerif", Font.PLAIN, 14);

    private static final Font FONTE_BOTAO =
            new Font("SansSerif", Font.BOLD, 14);

    private final SessaoUsuario sessao;
    private final VinculoIController vinculoController;
    private final ApplicationContext contexto;

    private JTextField txtBusca;
    private JTable tabela;
    private DefaultTableModel modelo;

    private JLabel lblMensagem;

    private List<Psicologo> psicologosEncontrados =
            new ArrayList<>();

    public TelaBuscarPsicologos(
            SessaoUsuario sessao,
            VinculoIController vinculoController,
            ApplicationContext contexto) {

        super("PsiConecta - Buscar psicólogos");

        this.sessao = sessao;
        this.vinculoController = vinculoController;
        this.contexto = contexto;

        montarTela();

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1070, 629);
        setMinimumSize(new Dimension(900, 580));
        setLocationRelativeTo(null);
    }

    private void montarTela() {

        PainelFundo raiz = new PainelFundo();
        raiz.setLayout(new BorderLayout());

        raiz.add(criarCabecalho(), BorderLayout.NORTH);
        raiz.add(criarConteudo(), BorderLayout.CENTER);

        setContentPane(raiz);
    }

    private JPanel criarCabecalho() {

        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        cabecalho.setBorder(
                BorderFactory.createEmptyBorder(15, 35, 10, 35)
        );

        JLabel nome = new JLabel("PsiConecta");

        nome.setFont(TITULO);
        nome.setForeground(BRANCO);

        cabecalho.add(nome, BorderLayout.WEST);

        return cabecalho;
    }

    private JPanel criarConteudo() {

        JPanel central = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 20, 5
        ));

        central.setOpaque(false);

        RoundedPanel cartao = new RoundedPanel(25, BRANCO);

        cartao.setLayout(new BorderLayout(15, 15));

        cartao.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        cartao.setPreferredSize(new Dimension(900, 490));

        // TÍTULO E DESCRIÇÃO
        JPanel painelTitulo = new JPanel();
        painelTitulo.setOpaque(false);
        painelTitulo.setLayout(new javax.swing.BoxLayout(
                painelTitulo, javax.swing.BoxLayout.Y_AXIS
        ));

        JLabel titulo = new JLabel("Encontre seu psicólogo");
        titulo.setFont(TITULO);
        titulo.setForeground(AZUL);
        titulo.setAlignmentX(CENTER_ALIGNMENT);

        JLabel descricao = new JLabel(
                "Pesquise profissionais e encontre alguém para acompanhar você."
        );
        descricao.setFont(SUBTITULO);
        descricao.setForeground(CINZA);
        descricao.setAlignmentX(CENTER_ALIGNMENT);

        painelTitulo.add(titulo);
        painelTitulo.add(javax.swing.Box.createVerticalStrut(8));
        painelTitulo.add(descricao);

        cartao.add(painelTitulo, BorderLayout.NORTH);

        // ÁREA CENTRAL
        JPanel painelCentral = new JPanel(new BorderLayout(10, 15));
        painelCentral.setOpaque(false);

        // PESQUISA
        JPanel painelBusca = new JPanel(new BorderLayout(10, 0));
        painelBusca.setOpaque(false);

        txtBusca = new JTextField();
        txtBusca.setFont(SUBTITULO);
        txtBusca.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 225, 230)
                ),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JButton btnBuscar = criarBotao("Buscar");
        btnBuscar.addActionListener(e -> buscarPsicologos());

        txtBusca.addActionListener(e -> buscarPsicologos());

        painelBusca.add(txtBusca, BorderLayout.CENTER);
        painelBusca.add(btnBuscar, BorderLayout.EAST);

        painelCentral.add(painelBusca, BorderLayout.NORTH);

        // TABELA
        modelo = new DefaultTableModel(
                new Object[]{"Nome", "E-mail", "CRP"}, 0
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        tabela = new JTable(modelo);
        tabela.setFont(SUBTITULO);
        tabela.setRowHeight(32);
        tabela.setSelectionBackground(new Color(190, 235, 235));
        tabela.setSelectionForeground(AZUL);
        tabela.getTableHeader().setFont(FONTE_BOTAO);
        tabela.getTableHeader().setBackground(AZUL);
        tabela.getTableHeader().setForeground(BRANCO);
        tabela.setShowVerticalLines(false);

        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 235, 238)
                )
        );

        painelCentral.add(rolagem, BorderLayout.CENTER);

        lblMensagem = new JLabel(
                "Digite pelo menos duas letras do nome para pesquisar.",
                SwingConstants.CENTER
        );

        lblMensagem.setFont(SUBTITULO);
        lblMensagem.setForeground(CINZA);

        painelCentral.add(lblMensagem, BorderLayout.SOUTH);

        cartao.add(painelCentral, BorderLayout.CENTER);

        // BOTÕES INFERIORES
        JPanel painelBotoes = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 0)
        );

        painelBotoes.setOpaque(false);

        JButton btnSolicitar = criarBotao("Solicitar vínculo");
        btnSolicitar.addActionListener(e -> solicitarVinculo());

        JButton btnVoltar = new JButton("Voltar ao menu");
        btnVoltar.setFont(FONTE_BOTAO);
        btnVoltar.setForeground(AZUL);
        btnVoltar.setBackground(BRANCO);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVoltar.addActionListener(e -> voltarMenu());

        painelBotoes.add(btnSolicitar);
        painelBotoes.add(btnVoltar);

        cartao.add(painelBotoes, BorderLayout.SOUTH);

        central.add(cartao);

        return central;
    }

    private void buscarPsicologos() {

        String nome = txtBusca.getText().trim();

        try {

            psicologosEncontrados =
                    vinculoController.buscarPsicologos(nome);

            modelo.setRowCount(0);

            for (Psicologo psicologo : psicologosEncontrados) {

                modelo.addRow(new Object[]{
                    psicologo.getUsuario().getNome(),
                    psicologo.getUsuario().getEmail(),
                    psicologo.getCrp()
                });
            }

            if (psicologosEncontrados.isEmpty()) {

                lblMensagem.setText(
                        "Nenhum psicólogo encontrado com esse nome."
                );

            } else {

                lblMensagem.setText(
                        psicologosEncontrados.size()
                        + " profissional(is) encontrado(s)."
                );
            }

        } catch (NegocioException e) {

            psicologosEncontrados.clear();
            modelo.setRowCount(0);

            lblMensagem.setText(e.getMessage());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível realizar a pesquisa: "
                    + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void solicitarVinculo() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um psicólogo na tabela.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int indice = tabela.convertRowIndexToModel(linha);

        Psicologo psicologo = psicologosEncontrados.get(indice);
        Paciente paciente = sessao.getPaciente();

        if (paciente == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seu perfil de paciente não foi encontrado.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja solicitar vínculo com "
                + psicologo.getUsuario().getNome() + "?",
                "Confirmar solicitação",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            vinculoController.solicitar(paciente, psicologo);

            JOptionPane.showMessageDialog(
                    this,
                    "Solicitação enviada com sucesso!\n"
                    + "Agora aguarde a resposta do psicólogo.",
                    "Solicitação enviada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            buscarPsicologos();

        } catch (NegocioException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Não foi possível solicitar",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao solicitar vínculo: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void voltarMenu() {

        contexto.getBean(
                br.com.ifba.psiconecta.usuario.view.TelaMenuPaciente.class
        ).setVisible(true);

        dispose();
    }

    private JButton criarBotao(String texto) {

        JButton botao = new JButton(texto);

        botao.setFont(FONTE_BOTAO);
        botao.setForeground(BRANCO);
        botao.setBackground(TURQUESA);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return botao;
    }

    private static class RoundedPanel extends JPanel {

        private final int raio;
        private final Color cor;

        public RoundedPanel(int raio, Color cor) {
            this.raio = raio;
            this.cor = cor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setColor(cor);
            g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.fillRoundRect(
                    0, 0,
                    getWidth(), getHeight(),
                    raio, raio
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    private class PainelFundo extends JPanel {

        private final Image imagem;

        public PainelFundo() {

            java.net.URL caminho =
                    getClass().getResource("/images/BG.png");

            if (caminho != null) {
                imagem = new ImageIcon(caminho).getImage();
            } else {
                imagem = null;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (imagem != null) {

                g.drawImage(
                        imagem,
                        0, 0,
                        getWidth(), getHeight(),
                        this
                );

            } else {

                g.setColor(FUNDO);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(0, 0, 0, 80));

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 880, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 880, 450));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 629));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JPanel panel;
    // End of variables declaration//GEN-END:variables
}

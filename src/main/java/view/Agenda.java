package view;

import connection.ConnectionFactory;
import controller.ContatoController;
import model.Contato;
import org.openpdf.text.DocumentException;
import service.RelatorioService;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URI;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Agenda extends JFrame {
    private JPanel pnlMain;
    private JPanel pnlHeader;
    private JPanel pnlBody;
    private JPanel pnlButton;
    private JPanel pnlFooter;
    private JTextField txtID;
    private JTextField txtNome;
    private JFormattedTextField txtFone;
    private JButton btnBuscar;
    private JButton btnWhatsapp;
    private JButton btnAdicionar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnRelatorio;
    private JButton btnLimpar;
    private JLabel lblSobre;
    private JLabel lblID;
    private JLabel lblNome;
    private JLabel lblFone;
    private JLabel lblDataBase;
    private JLabel lblBanco;
    private JLabel lblBullet;
    private JLabel lblData;

    private final ContatoController contatoController = new ContatoController();

    private final RelatorioService relatorioService = new RelatorioService();

    private static class LimiteCaracteres extends DocumentFilter {

        private final int limite;

        public LimiteCaracteres(int limite) {
            this.limite = limite;
        }

        @Override
        public void insertString(FilterBypass fb, int offset,
                                 String texto, AttributeSet atributos)
                throws BadLocationException {

            replace(fb, offset, 0, texto, atributos);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int tamanho,
                            String texto, AttributeSet atributos)
                throws BadLocationException {

            if (texto == null) {
                texto = "";
            }

            int tamanhoAtual = fb.getDocument().getLength();

            int novoTamanho = tamanhoAtual - tamanho + texto.length();

            if (novoTamanho <= limite) {
                fb.replace(offset, tamanho, texto, atributos);
            }
        }
    }

    public Agenda() {
        setContentPane(pnlMain);
        setSize(600, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Agenda");
        ImageIcon icone = new ImageIcon(getClass().getResource("/icons/favicon.png"));
        setIconImage(icone.getImage());
        setLocationRelativeTo(null);
        setResizable(false);

        getRootPane().setDefaultButton(btnBuscar);

        btnBuscar.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
        btnWhatsapp.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
        lblSobre.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));

        AbstractDocument documentoTxtNome = (AbstractDocument) txtNome.getDocument();
        documentoTxtNome.setDocumentFilter(new LimiteCaracteres(50));

        try {
            MaskFormatter mascaraFone = new MaskFormatter("(##) #####-####");
            mascaraFone.setPlaceholderCharacter('_');
            txtFone.setFormatterFactory(new DefaultFormatterFactory(mascaraFone));
            txtFone.setFocusLostBehavior(JFormattedTextField.PERSIST);
        } catch (ParseException e) {
            System.err.println(e.getMessage());
        }

        atualizarData();

        lblSobre.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                sobre();
            }
        });

        verificarConexao();

        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarContato();
            }
        });

        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpar();
            }
        });

        btnRelatorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gerarRelatorio();
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarContato();
            }
        });

        btnWhatsapp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acessarWhatsapp();
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarContato();
            }
        });

        btnExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluirContato();
            }
        });
    }

    private void atualizarData() {
        LocalDate hoje = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        lblData.setText(hoje.format(formato));
    }

    private void sobre() {
        Sobre sobre = new Sobre();
        sobre.setVisible(true);
    }

    private void verificarConexao() {
        ConnectionFactory conexao = new ConnectionFactory();

        if (conexao.testarConexao() == true) {
            lblBanco.setText("Banco conectado");
            lblDataBase.setIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/dbon.png"))));
            lblBullet.setForeground(Color.green);
        } else {
            lblBanco.setText("Banco desconectado");
            lblDataBase.setIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/dboff.png"))));
            lblBullet.setForeground(Color.red);
        }
    }

    private void adicionarContato() {
        Contato contato = new Contato();

        contato.setNome(txtNome.getText());
        contato.setFone(txtFone.getText());

        try {
            contatoController.adicionar(contato);

            JOptionPane.showMessageDialog(
                    this,
                    "Contato cadastrado com sucesso!",
                    "Agenda de Contatos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            limpar();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage(),
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível cadastrar o contato. \n" + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpar() {
        txtID.setText(null);
        txtNome.setText(null);
        txtFone.setValue(null);
        txtNome.requestFocusInWindow();
        btnAdicionar.setEnabled(true);
    }

    private void gerarRelatorio() {
        try {
            relatorioService.gerarRelatorioContatos();
            JOptionPane.showMessageDialog(
                    this,
                    "Relatório gerado com sucesso!",
                    "Relatório",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (SQLException | IOException | DocumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gerar o relatório.\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void buscarContato() {
        try {
            Contato contato = contatoController.buscarPorNome(txtNome.getText());

            if (contato != null) {
                txtID.setText(String.valueOf(contato.getIdContato()));
                txtNome.setText(contato.getNome());
                txtFone.setText(contato.getFone());
                btnAdicionar.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Nenhum contato encontrado",
                        "Agenda de Contatos",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao buscar contato.\n"
            );
        }
    }

    private void acessarWhatsapp() {
        String fone = txtFone.getText();

        if (fone == null || !fone.matches("\\(\\d{2}\\) \\d{5}-\\d{4}")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe um telefone válido antes de abrir o WhatsApp.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
            txtFone.requestFocusInWindow();
            return;
        }

        fone = fone.replaceAll("\\D", "");
        String url = "https://web.whatsapp.com/send?phone=55" + fone;

        try {
            Desktop desktop = Desktop.getDesktop();
            URI uri = new URI(url);
            desktop.browse(uri);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível abrir o WhatsApp Web.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
            System.err.println(e.getMessage());
        }
    }

    private void editarContato() {
        try {
            if (txtID.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Busque um contato antes de editar.");
            }

            Contato contato = new Contato();
            contato.setIdContato(Integer.parseInt(txtID.getText()));
            contato.setNome(txtNome.getText());
            contato.setFone(txtFone.getText());

            boolean atualizado = contatoController.editar(contato);

            if (atualizado == true) {
                JOptionPane.showMessageDialog(
                        this,
                        "Contato atualizado com sucesso!",
                        "Agenda de Contatos",
                        JOptionPane.INFORMATION_MESSAGE);
                limpar();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Contato não encontrado para atualização.",
                        "Agenda de Contatos",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage(),
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível editar o contato.\n" + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void excluirContato() {
        try {
            if (txtID.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Busque um contato antes de excluir.");
            }

            int idContato = Integer.parseInt(txtID.getText());

            int resposta = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente excluir este contato?",
                    "Confirmar exclusão.",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (resposta == JOptionPane.YES_OPTION) {
                boolean excluido = contatoController.excluir(idContato);

                if (excluido == true) {
                    limpar();

                    JOptionPane.showMessageDialog(
                            this,
                            "Contato excluído com sucesso!",
                            "Agenda de Contatos",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Contato não encontrado para exclusão.",
                            "Erro ao excluir contato",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir contato.\n" + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

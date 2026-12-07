package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;

public class Sobre extends JDialog {
    private JPanel contentPane;
    private JButton btnOK;
    private JLabel lblGithub;

    public Sobre() {
        setSize(380, 230);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setTitle("Sobre");
        ImageIcon icone = new ImageIcon(getClass().getResource("/icons/favicon.png"));
        setIconImage(icone.getImage());
        setResizable(false);
        setLocationRelativeTo(null);
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(btnOK);

        lblGithub.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));

        btnOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });
        lblGithub.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                acessarGithub("https://github.com/andersonwilmer");
            }
        });
    }

    private void onOK() {
        // add your code here
        dispose();
    }
    private void acessarGithub(String url) {
        Desktop desktop = Desktop.getDesktop();
        try {
            URI uri = new URI(url);
            desktop.browse(uri);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

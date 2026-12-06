package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

public class Latihan03 extends JFrame {

    private final String EMAIL_ANDA = "252310049@student.ibik.ac.id";
    private final String NPM_ANDA = "252310049";
    private final String NAMA_ANDA = "Ibnu Sabil";

    Latihan03() {
        pack();
        setSize(320, 280);
        setLocationRelativeTo(null);
        setTitle("Latihan 03");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan03();
    }

    private void GenerateUI(Latihan03 frame) {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        frame.setContentPane(mainPanel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        mainPanel.add(panel1, BorderLayout.CENTER);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(22, 23, 80, 16);
        panel1.add(lblEmail);

        final JTextField textEmail = new JTextField();
        textEmail.setBounds(105, 18, 169, 30);
        panel1.add(textEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(22, 69, 61, 16);
        panel1.add(lblPassword);

        final JPasswordField textPassword = new JPasswordField();
        textPassword.setBounds(105, 64, 169, 30);
        panel1.add(textPassword);

        JCheckBox chkRemember = new JCheckBox("Remember password ?");
        chkRemember.setBounds(105, 100, 169, 30);
        panel1.add(chkRemember);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(105, 145, 169, 40);
        panel1.add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = textEmail.getText().trim();
                String password = new String(textPassword.getPassword());

                if (email.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Silahkan mengisi data dengan benar",
                            "Peringatan",
                            JOptionPane.ERROR_MESSAGE);
                } else if (!email.equalsIgnoreCase(EMAIL_ANDA) || !password.equals(NPM_ANDA)) {
                    JOptionPane.showMessageDialog(null,
                            "Data yang anda masukan salah",
                            "Login Gagal",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Selamat Datang " + NAMA_ANDA,
                            "Login Berhasil",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        mainPanel.add(lblCopyright, BorderLayout.SOUTH);
    }
}
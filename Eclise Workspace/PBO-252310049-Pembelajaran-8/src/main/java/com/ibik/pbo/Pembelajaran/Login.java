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

public class Login extends JFrame implements ActionListener {

    private final String EMAIL_ASDOS = "asdos.pbo@ibik.ac.id";
    private final String PASSWORD_ASDOS = "123456";

    private JTextField textEmail;
    private JPasswordField textPassword;
    private JCheckBox chkRemember;
    private JButton btnRegister;
    private JButton btnLogin;

    Login() {
        pack();
        setSize(320, 280);
        setLocationRelativeTo(null);
        setTitle("Login");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }

    private void GenerateUI(Login frame) {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        frame.setContentPane(mainPanel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        mainPanel.add(panel1, BorderLayout.CENTER);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(22, 23, 80, 16);
        panel1.add(lblEmail);

        textEmail = new JTextField(EMAIL_ASDOS);
        textEmail.setBounds(105, 18, 169, 30);
        panel1.add(textEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(22, 69, 61, 16);
        panel1.add(lblPassword);

        textPassword = new JPasswordField(PASSWORD_ASDOS);
        textPassword.setBounds(105, 64, 169, 30);
        panel1.add(textPassword);

        chkRemember = new JCheckBox("Remember password ?");
        chkRemember.setBounds(105, 100, 169, 30);
        panel1.add(chkRemember);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(105, 145, 80, 40);
        btnRegister.addActionListener(this);
        panel1.add(btnRegister);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(194, 145, 80, 40);
        btnLogin.addActionListener(this);
        panel1.add(btnLogin);

        JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        mainPanel.add(lblCopyright, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegister) {
            Register registerFrame = new Register();
            registerFrame.setVisible(true);
            dispose();
        } else if (e.getSource() == btnLogin) {
            String email = textEmail.getText().trim();
            String password = new String(textPassword.getPassword());

            if (email.equalsIgnoreCase(EMAIL_ASDOS) && password.equals(PASSWORD_ASDOS)) {
                JOptionPane.showMessageDialog(null,
                        "Selamat datang Asisten Dosen PBO",
                        "Data ditemukan",
                        JOptionPane.INFORMATION_MESSAGE);
                FormPenilaian formFrame = new FormPenilaian();
                formFrame.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null,
                        "Data tidak ditemukan. Silakan periksa kembali email dan password anda.",
                        "Login Gagal",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
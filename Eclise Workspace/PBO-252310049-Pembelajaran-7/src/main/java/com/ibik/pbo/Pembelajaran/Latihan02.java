package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

public class Latihan02 extends JFrame {

    Latihan02() {
        pack();
        setSize(320, 360);
        setLocationRelativeTo(null);
        setTitle("Latihan 02");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan02();
    }

    private void GenerateUI(Latihan02 frame) {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        frame.setContentPane(mainPanel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        mainPanel.add(panel1, BorderLayout.CENTER);

        JLabel lblFullname = new JLabel("Fullname");
        lblFullname.setBounds(22, 23, 80, 16);
        panel1.add(lblFullname);

        final JTextField textFullname = new JTextField();
        textFullname.setBounds(105, 18, 169, 30);
        panel1.add(textFullname);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(22, 69, 61, 16);
        panel1.add(lblEmail);

        final JTextField textEmail = new JTextField();
        textEmail.setBounds(105, 64, 169, 30);
        panel1.add(textEmail);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(22, 109, 61, 16);
        panel1.add(lblPhone);

        final JTextField txtPhone = new JTextField();
        txtPhone.setBounds(105, 104, 169, 30);
        panel1.add(txtPhone);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(22, 150, 61, 16);
        panel1.add(lblGender);

        final JRadioButton radioGender1 = new JRadioButton("Female");
        radioGender1.setBounds(105, 145, 100, 30);
        panel1.add(radioGender1);

        final JRadioButton radioGender2 = new JRadioButton("Male");
        radioGender2.setBounds(200, 145, 100, 30);
        panel1.add(radioGender2);

        ButtonGroup bg = new ButtonGroup();
        bg.add(radioGender1);
        bg.add(radioGender2);

        JLabel lblCityzen = new JLabel("Citizenship");
        lblCityzen.setBounds(22, 190, 100, 16);
        panel1.add(lblCityzen);

        String country[] = {"Indonesia", "India", "Aus", "U.S.A", "England", "Newzealand"};
        final JComboBox<String> selectCitizen = new JComboBox<String>(country);
        selectCitizen.setBounds(105, 185, 169, 30);
        panel1.add(selectCitizen);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(105, 230, 169, 40);
        panel1.add(btnSubmit);

        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fullname = textFullname.getText().trim();
                String email = textEmail.getText().trim();
                String phone = txtPhone.getText().trim();
                boolean genderDipilih = radioGender1.isSelected() || radioGender2.isSelected();

                if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty() || !genderDipilih) {
                    JOptionPane.showMessageDialog(null,
                            "Data tidak boleh kosong. Silakan periksa kembali isian anda.",
                            "Peringatan",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    String gender = radioGender1.isSelected() ? "Female" : "Male";
                    String citizenship = (String) selectCitizen.getSelectedItem();

                    JOptionPane.showMessageDialog(null,
                            "Data anda adalah:\n"
                                    + "Fullname: " + fullname + "\n"
                                    + "Email: " + email + "\n"
                                    + "Phone: " + phone + "\n"
                                    + "Gender: " + gender + "\n"
                                    + "Citizenship: " + citizenship,
                            "Berhasil ditambahkan",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        mainPanel.add(lblCopyright, BorderLayout.SOUTH);
    }
}
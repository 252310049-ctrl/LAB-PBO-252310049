package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class Latihan01 extends JFrame {

    Latihan01() {
        pack();
        setLocationRelativeTo(null);
        setSize(200, 120);
        setTitle("Latihan 01");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan01();
    }

    private void GenerateUI(Latihan01 frame) {
        final String teksJepang = "\u30CF\u30ED\u30FC";
        final String teksThai = "\u0E17\u0E38\u0E01\u0E04\u0E19";

        final Font fontThai = new Font("Tahoma", Font.PLAIN, 12);

        JButton button1 = new JButton(teksJepang);
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        teksJepang + " is a word for 'Hello'",
                        "You just click " + teksJepang,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton button2 = new JButton(teksThai);
        button2.setFont(fontThai);
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JLabel pesan = new JLabel(teksThai + " is a word for 'Everyone'");
                pesan.setFont(fontThai);
                JOptionPane.showMessageDialog(null,
                        pesan,
                        "You just click " + teksThai,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton button3 = new JButton("IBIK");
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                        "You just click IBIK",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        frame.add(button1);
        frame.add(button2);
        frame.add(button3);
        frame.setLayout(new FlowLayout());
    }
}
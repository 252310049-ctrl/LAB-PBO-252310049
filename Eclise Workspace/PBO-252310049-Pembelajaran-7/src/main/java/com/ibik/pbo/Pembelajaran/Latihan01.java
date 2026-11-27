package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class Latihan01 extends JFrame {

    private static final String TEXT_JEPANG = "\u30CF\u30ED\u30FC";
    private static final String TEXT_THAI = "\u0E17\u0E38\u0E01\u0E04\u0E19";

    Latihan01() {
        setSize(300, 120);
        setLocationRelativeTo(null);
        setTitle("Latihan 01");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan01();
    }

    private void GenerateUI(Latihan01 frame) {
        JButton button1 = new JButton(TEXT_JEPANG);
        JButton button2 = new JButton(TEXT_THAI);
        JButton button3 = new JButton("IBIK");

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        TEXT_JEPANG + " is a word for 'Hello'",
                        "You just click " + TEXT_JEPANG,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        TEXT_THAI + " is a word for 'Everyone'",
                        "You just click " + TEXT_THAI,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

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
    }
}

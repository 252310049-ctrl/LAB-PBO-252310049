package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

public class FormPenilaian extends JFrame {

    FormPenilaian() {
        pack();
        setSize(800, 480);
        setLocationRelativeTo(null);
        setTitle("Latihan 05");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FormPenilaian();
    }

    private void GenerateUI(FormPenilaian frame) {
        JMenuBar menuBar = new JMenuBar();

        String lblMenu[] = {"File", "Edit", "Help"};
        String lblSubMenuFile[] = {"New", "Save", "Exit"};

        JMenu menus[] = new JMenu[lblMenu.length];
        for (int i = 0; i < menus.length; i++) {
            menus[i] = new JMenu();
            menus[i].setText(lblMenu[i]);
            menuBar.add(menus[i]);
        }

        JMenuItem subMenu[] = new JMenuItem[lblSubMenuFile.length];
        for (int i = 0; i < subMenu.length; i++) {
            subMenu[i] = new JMenuItem();
            subMenu[i].setText(lblSubMenuFile[i]);
            menus[0].add(subMenu[i]);
        }
        frame.setJMenuBar(menuBar);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        frame.setContentPane(mainPanel);

        JLabel lblJudul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Dialog", Font.PLAIN, 20));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        mainPanel.add(lblJudul, BorderLayout.NORTH);

        JPanel panelData = new JPanel();
        panelData.setLayout(null);
        panelData.setPreferredSize(new Dimension(300, 0));
        panelData.setBorder(BorderFactory.createTitledBorder("Data Mahasiswa"));
        mainPanel.add(panelData, BorderLayout.WEST);

        JLabel lblNpm = new JLabel("NPM");
        lblNpm.setBounds(20, 30, 100, 16);
        panelData.add(lblNpm);

        JTextField textNpm = new JTextField();
        textNpm.setBounds(20, 50, 260, 30);
        panelData.add(textNpm);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(20, 95, 100, 16);
        panelData.add(lblNama);

        JTextField textNama = new JTextField();
        textNama.setBounds(20, 115, 260, 30);
        panelData.add(textNama);

        JLabel lblNilai = new JLabel("Nilai");
        lblNilai.setBounds(20, 160, 100, 16);
        panelData.add(lblNilai);

        String nilai[] = {"A", "B", "C", "D", "E", "F"};
        ButtonGroup bg = new ButtonGroup();
        for (int i = 0; i < nilai.length; i++) {
            JRadioButton radioNilai = new JRadioButton(nilai[i]);
            radioNilai.setBounds(20 + (i * 44), 185, 44, 30);
            panelData.add(radioNilai);
            bg.add(radioNilai);
        }

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(20, 240, 80, 35);
        panelData.add(btnSave);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(110, 240, 80, 35);
        panelData.add(btnDelete);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(200, 240, 80, 35);
        panelData.add(btnClear);

        String data[][] = {{"212310018", "FATHURAHMAN AL FARIDZI", "B"},
                {"212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C"},
                {"212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A"}};
        String column[] = {"NPM", "Nama", "Nilai"};

        JTable jt = new JTable(data, column);
        JScrollPane sp = new JScrollPane(jt);
        mainPanel.add(sp, BorderLayout.CENTER);
    }
}
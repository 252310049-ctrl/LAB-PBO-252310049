package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class KeyListenerRoket extends JFrame implements KeyListener {

    private JLabel lblImage;
    private ImageIcon kanan;
    private ImageIcon kiri;

    private int x = 100;
    private int y = 80;
    private final int LEBAR = 80;
    private final int TINGGI = 50;
    private final int LANGKAH = 10;

    KeyListenerRoket() {
        pack();
        setSize(600, 300);
        setLocationRelativeTo(null);
        setTitle("Contoh Key Listener");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        initialize(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new KeyListenerRoket();
    }

    private void initialize(KeyListenerRoket frame) {
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLUE);

        String packageName = "com/ibik/pbo/Pembelajaran/images/";
        URL kanan_path = KeyListenerRoket.class.getClassLoader().getResource(packageName + "roket_kanan.png");
        URL kiri_path = KeyListenerRoket.class.getClassLoader().getResource(packageName + "roket_kiri.png");

        if (kanan_path == null || kiri_path == null) {
            JOptionPane.showMessageDialog(null,
                    "Gambar roket tidak ditemukan di folder src/main/resources/" + packageName,
                    "Gambar tidak ada",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }

        ImageIcon kananAsli = new ImageIcon(kanan_path);
        kanan = new ImageIcon(kananAsli.getImage().getScaledInstance(LEBAR, TINGGI, Image.SCALE_SMOOTH));
        ImageIcon kiriAsli = new ImageIcon(kiri_path);
        kiri = new ImageIcon(kiriAsli.getImage().getScaledInstance(LEBAR, TINGGI, Image.SCALE_SMOOTH));

        lblImage = new JLabel(kanan);
        lblImage.setBounds(x, y, LEBAR, TINGGI);
        frame.add(lblImage);

        frame.addKeyListener(frame);
        frame.setFocusable(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int kode = e.getKeyCode();

        if (kode == KeyEvent.VK_A || kode == KeyEvent.VK_LEFT) {
            x = x - LANGKAH;
        } else if (kode == KeyEvent.VK_D || kode == KeyEvent.VK_RIGHT) {
            x = x + LANGKAH;
        } else if (kode == KeyEvent.VK_W || kode == KeyEvent.VK_UP) {
            y = y - LANGKAH;
        } else if (kode == KeyEvent.VK_S || kode == KeyEvent.VK_DOWN) {
            y = y + LANGKAH;
        }

        int maxX = getContentPane().getWidth() - LEBAR;
        int maxY = getContentPane().getHeight() - TINGGI;

        if (x <= 0) {
            x = 0;
            lblImage.setIcon(kanan);
        }
        if (y <= 0) {
            y = 0;
            lblImage.setIcon(kanan);
        }
        if (x >= maxX) {
            x = maxX;
            lblImage.setIcon(kiri);
        }
        if (y >= maxY) {
            y = maxY;
            lblImage.setIcon(kiri);
        }

        lblImage.setLocation(x, y);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}
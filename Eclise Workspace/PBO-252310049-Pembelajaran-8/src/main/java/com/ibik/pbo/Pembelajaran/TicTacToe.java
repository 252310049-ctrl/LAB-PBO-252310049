package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.event.MouseInputListener;

public class TicTacToe extends JFrame implements MouseInputListener {

    private JLabel lblScore;
    private JButton[] cells = new JButton[9];
    private String giliran = "X";
    private int scoreX = 0;
    private int scoreO = 0;

    TicTacToe() {
        pack();
        setSize(300, 340);
        setLocationRelativeTo(null);
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        initialize(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new TicTacToe();
    }

    private void initialize(TicTacToe frame) {
        frame.setLayout(new BorderLayout());

        lblScore = new JLabel("Score X:0 O:0", SwingConstants.CENTER);
        frame.add(lblScore, BorderLayout.NORTH);

        JPanel panelBoard = new JPanel();
        panelBoard.setLayout(new GridLayout(3, 3));
        for (int i = 0; i < cells.length; i++) {
            cells[i] = new JButton();
            cells[i].setFont(new Font("Dialog", Font.BOLD, 32));
            cells[i].addMouseListener(frame);
            panelBoard.add(cells[i]);
        }
        frame.add(panelBoard, BorderLayout.CENTER);
    }

    private String cekPemenang() {
        int[][] garis = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };
        for (int[] g : garis) {
            String a = cells[g[0]].getText();
            if (!a.isEmpty() && a.equals(cells[g[1]].getText()) && a.equals(cells[g[2]].getText())) {
                return a;
            }
        }
        return "";
    }

    private boolean papanPenuh() {
        for (int i = 0; i < cells.length; i++) {
            if (cells[i].getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void resetPapan() {
        for (int i = 0; i < cells.length; i++) {
            cells[i].setText("");
        }
        giliran = "X";
    }

    private void updateScore() {
        lblScore.setText("Score X:" + scoreX + " O:" + scoreO);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        JButton klik = (JButton) e.getSource();
        if (!klik.getText().isEmpty()) {
            return;
        }

        klik.setText(giliran);
        String pemenang = cekPemenang();

        if (!pemenang.isEmpty()) {
            if (pemenang.equals("X")) {
                scoreX++;
            } else {
                scoreO++;
            }
            updateScore();
            int skor = pemenang.equals("X") ? scoreX : scoreO;
            JOptionPane.showMessageDialog(null, pemenang + " got point " + skor);
            resetPapan();
        } else if (papanPenuh()) {
            JOptionPane.showMessageDialog(null, "Draw, no one got point");
            resetPapan();
        } else {
            giliran = giliran.equals("X") ? "O" : "X";
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mouseDragged(MouseEvent e) {}

    @Override
    public void mouseMoved(MouseEvent e) {}
}
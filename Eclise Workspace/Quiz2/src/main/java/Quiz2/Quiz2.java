package Quiz2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Random;

public class Quiz2 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel skorPlayer;
	private JLabel skorComputer;
	private JLabel hasilPlayer;
	private JLabel hasilComputer;

	private int scorePlayer = 0;
	private int scoreComputer = 0;
	private String[] pilihan = { "batu", "gunting", "kertas" };
	private Random random = new Random();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Quiz2 frame = new Quiz2();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Quiz2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel labelSkor = new JLabel("SKOR");
		labelSkor.setBounds(204, 11, 45, 13);
		contentPane.add(labelSkor);

		skorPlayer = new JLabel("0");
		skorPlayer.setBounds(168, 29, 20, 13);
		contentPane.add(skorPlayer);

		JLabel labelStrip = new JLabel("-");
		labelStrip.setBounds(215, 29, 20, 13);
		contentPane.add(labelStrip);

		skorComputer = new JLabel("0");
		skorComputer.setBounds(260, 29, 20, 13);
		contentPane.add(skorComputer);

		JLabel labelPlayer = new JLabel("PLAYER");
		labelPlayer.setBounds(32, 47, 70, 13);
		contentPane.add(labelPlayer);

		JLabel labelComputer = new JLabel("COMPUTER");
		labelComputer.setBounds(361, 47, 70, 13);
		contentPane.add(labelComputer);

		JButton batuButton = new JButton("BATU");
		batuButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				play("batu");
			}
		});
		batuButton.setBounds(27, 69, 87, 20);
		contentPane.add(batuButton);

		JButton guntingButton = new JButton("GUNTING");
		guntingButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				play("gunting");
			}
		});
		guntingButton.setBounds(27, 122, 87, 20);
		contentPane.add(guntingButton);

		JButton kertasButton = new JButton("KERTAS");
		kertasButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				play("kertas");
			}
		});
		kertasButton.setBounds(27, 177, 87, 20);
		contentPane.add(kertasButton);

		hasilPlayer = new JLabel("");
		hasilPlayer.setBounds(134, 126, 80, 13);
		contentPane.add(hasilPlayer);

		hasilComputer = new JLabel("");
		hasilComputer.setBounds(284, 126, 80, 13);
		contentPane.add(hasilComputer);
	}

	private void play(String pilihanPlayer) {
		JOptionPane jop = new JOptionPane();
		String pilihanComputer = pilihan[random.nextInt(3)];

		hasilPlayer.setText(pilihanPlayer);
		hasilComputer.setText(pilihanComputer);

		if (pilihanPlayer.equals(pilihanComputer)) {
			jop.showMessageDialog(contentPane, "DRAW");
		} else if (
				(pilihanPlayer.equals("batu") && pilihanComputer.equals("gunting")) ||
				(pilihanPlayer.equals("gunting") && pilihanComputer.equals("kertas")) ||
				(pilihanPlayer.equals("kertas") && pilihanComputer.equals("batu"))
			) {
			scorePlayer++;
			skorPlayer.setText(String.valueOf(scorePlayer));
			jop.showMessageDialog(contentPane, "PLAYER WINS");
		} else {
			scoreComputer++;
			skorComputer.setText(String.valueOf(scoreComputer));
			jop.showMessageDialog(contentPane, "COMPUTER WINS");
		}
	}
}
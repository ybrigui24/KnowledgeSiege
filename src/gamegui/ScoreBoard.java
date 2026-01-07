package gamegui;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import game.GameEngine;

import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JTable;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JButton;

/**
 * a GUI class representing the scoreboard of the game showing the scores of the players.
 */
public class ScoreBoard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	
	public ScoreBoard(GameEngine engine) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 800);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLayeredPane panel = new JLayeredPane();
		panel.setBounds(6, 6, 1188, 760);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblBackground = new JLabel();
		lblBackground.setBounds(0, 0, 1188, 760);
		lblBackground.setIcon(new ImageIcon(new ImageIcon("data/images/ScorBoardBackground.png")
				                                .getImage()
				                                .getScaledInstance(1188, 760, Image.SCALE_SMOOTH)));
		panel.add(lblBackground, JLayeredPane.DEFAULT_LAYER);
		
		
		
		table = new JTable(engine.getScoreTable());
		
		
		table.setForeground(new Color(201, 195, 173));
		table.setBackground(new Color(31, 49, 40));
		table.setFont(new Font("Futura", Font.BOLD | Font.ITALIC, 20));
		table.setRowHeight(30);
		table.setIntercellSpacing(new Dimension(10, 5));
		table.setShowGrid(true);
		table.setFillsViewportHeight(true);
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(244, 189, 682, 494);
		panel.add(scrollPane, JLayeredPane.PALETTE_LAYER);
		
		JButton btnBackToLogin = new JButton("BACK TO LOGIN");
		btnBackToLogin.setFont(new Font("Futura", Font.BOLD, 20));
		btnBackToLogin.setBounds(938, 678, 200, 44);
		btnBackToLogin.addActionListener(_ -> engine.main(null));
		
		panel.add(btnBackToLogin, JLayeredPane.PALETTE_LAYER );
		
		
		
		
		
		
		
		
		
	}
}

package gamegui;


import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import game.GameEngine;
import javax.swing.JLayeredPane;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JProgressBar;
import java.awt.event.KeyAdapter;

import java.awt.Font;
import javax.swing.SwingConstants;


/**
 * a GUI class representing the main game area and graphics.
 */
public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private GameEngine engine;
	private JLayeredPane gameArea;
	private JLayeredPane scoreArea;
	private JLayeredPane shotBoxTextArea;
	private JProgressBar healthBar ;
	private JLabel lblHealth;
	private JLabel lblScoretxt;
	private JLabel lblScoreint;
	private String scoreInt;
	private JLabel lblQuestion;
	private JLabel lblInfo;
	

	
	public MainFrame(GameEngine engine) {
		this.engine = engine;
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 800);
		contentPane = new JPanel();
		contentPane.setBackground(Color.LIGHT_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		gameArea = new JLayeredPane() {
		      @Override
		      protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        engine.renderAll(g);
		      }
		    };
		gameArea.setBounds(6, 6, 940, 624);
		contentPane.add(gameArea);
		gameArea.setFocusable(true);
		gameArea.requestFocusInWindow();  
		gameArea.addKeyListener(new KeyAdapter() {
		    @Override
		    public void keyPressed(KeyEvent e) {
		    	 int key = e.getKeyCode();
		         if (key == KeyEvent.VK_LEFT) {
		             engine.getPlayer().moveLeft();
		         } else if (key == KeyEvent.VK_RIGHT) {
		             engine.getPlayer().moveRight();
		         } 
		         gameArea.repaint();
		         
		         
		           
		        }
		    
		          
		        
		    }
		
		);
		
	    
		
		scoreArea = new JLayeredPane();
		scoreArea.setBounds(958, 6, 236, 624);
		contentPane.add(scoreArea);
		
		healthBar = new JProgressBar();
		healthBar.setFont(new Font("Futura", Font.PLAIN, 17));
		healthBar.setValue(100);
		healthBar.setStringPainted(true);
		
		healthBar.setForeground(Color.RED);
		healthBar.setBackground(Color.GRAY);
		
		healthBar.setBounds(30, 126, 182, 35);
		scoreArea.add(healthBar);
		
		lblHealth = new JLabel("Health:");
		lblHealth.setForeground(Color.WHITE);
		lblHealth.setHorizontalAlignment(SwingConstants.CENTER);
		lblHealth.setFont(new Font("Futura", Font.BOLD, 20));
		lblHealth.setBounds(30, 79, 182, 35);
		scoreArea.add(lblHealth);
		
		lblScoretxt = new JLabel("Score:");
		lblScoretxt.setForeground(Color.WHITE);
		lblScoretxt.setHorizontalAlignment(SwingConstants.CENTER);
		lblScoretxt.setFont(new Font("Futura", Font.BOLD, 20));
		lblScoretxt.setBounds(30, 202, 182, 35);
		scoreArea.add(lblScoretxt);
		
		lblScoreint = new JLabel(scoreInt);
		lblScoreint.setForeground(Color.WHITE);
		lblScoreint.setHorizontalAlignment(SwingConstants.CENTER);
		lblScoreint.setFont(new Font("Futura", Font.BOLD, 20));
		lblScoreint.setBounds(30, 246, 182, 35);
		scoreArea.add(lblScoreint);
		
		shotBoxTextArea = new JLayeredPane();
		shotBoxTextArea.setBounds(6, 642, 1188, 124);
		contentPane.add(shotBoxTextArea);
		
		lblQuestion = new JLabel("Question: " );
		lblQuestion.setFont(new Font("Futura", Font.BOLD, 20));
		lblQuestion.setBounds(78, 2, 884, 52);
		shotBoxTextArea.add(lblQuestion);
		
		lblInfo = new JLabel("Info: ");
		lblInfo.setFont(new Font("Futura", Font.BOLD, 20));
		lblInfo.setBounds(78, 66, 756, 52);
		shotBoxTextArea.add(lblInfo);
		
		JLabel TextAreaBackground = new JLabel();
		TextAreaBackground.setBounds(0, 0, 1188, 124);
		TextAreaBackground.setIcon(new ImageIcon(new ImageIcon("data/images/TextAreaBackground.png")
				                                     .getImage()
				                                     .getScaledInstance(1188, 124, Image.SCALE_SMOOTH)));
		shotBoxTextArea.add(TextAreaBackground, JLayeredPane.DEFAULT_LAYER );
		
		JLabel ScoreAreaBackground = new JLabel();
		ScoreAreaBackground.setBounds(0, 0, 236, 624);
		ScoreAreaBackground.setIcon(new ImageIcon(new ImageIcon("data/images/ScoreAreaBackground.png")
				                                     .getImage()
				                                     .getScaledInstance(236, 624, Image.SCALE_SMOOTH)));
		scoreArea.add(ScoreAreaBackground, JLayeredPane.DEFAULT_LAYER );
		
		
		
		
		
		
		
		
		
	}
	
	public void refreshGameArea() {
	    gameArea.repaint();
	  }

	public JLayeredPane getGameArea() {
	    return gameArea;
	  }
	
	public void setPlayerHP(int hp) {
	    healthBar.setValue(hp);
	}

	
	public JProgressBar getHealthBar() {
	    return healthBar;
	}
	
	public JLabel getScoreLabel( ) {
		return lblScoreint;
	}
	public JLabel getQuestionLabel( ) {
		return lblQuestion;
	}
	public JLabel getInfoLabel( ) {
		return lblInfo;
	}
	
	public JLayeredPane getTextArea() {
	    return shotBoxTextArea;
	  }
	
	
	
	
	
	
	
	
}

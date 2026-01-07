package gamegui;



import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;



import game.GameEngine;

import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.SwingConstants;
import java.awt.Font;


import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;





import java.awt.Component;

/**
 * a GUI class representing the start page of the game.
 */
public class LogInFrame extends JFrame  {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField userNameField;
	private JTextField passwordField;
	private final GameEngine engine;
	

	
	
	public LogInFrame(GameEngine engine) {
		
		
		this.engine = engine;
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 800);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLayeredPane panel = new JLayeredPane();
		panel.setBounds(6, 6, 1174, 760);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel background = new JLabel(new ImageIcon(new ImageIcon("data/images/Background.png")
                                                         .getImage()
                                                         .getScaledInstance(1174, 760, java.awt.Image.SCALE_SMOOTH)));
		background.setBounds(0, 0, 1174, 760);
		panel.add(background, JLayeredPane.DEFAULT_LAYER);

		
		JLabel lblGameTitle = new JLabel("");
		lblGameTitle.setIcon(new ImageIcon(new ImageIcon("data/images/GameTitle.png")
                                              .getImage()
                                              .getScaledInstance(450, 300, java.awt.Image.SCALE_SMOOTH)));
				                         
		lblGameTitle.setFont(new Font("Futura", Font.BOLD | Font.ITALIC, 20));
		lblGameTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblGameTitle.setBounds(321, 0, 595, 326);
		panel.add(lblGameTitle, JLayeredPane.PALETTE_LAYER);
		
		JLabel lblLoginregister = new JLabel("Login/Register");
		lblLoginregister.setHorizontalAlignment(SwingConstants.CENTER);
		lblLoginregister.setFont(new Font("Futura", Font.BOLD, 24));
		lblLoginregister.setBounds(304, 338, 224, 50);
		panel.add(lblLoginregister, JLayeredPane.PALETTE_LAYER);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setHorizontalAlignment(SwingConstants.CENTER);
		lblPassword.setFont(new Font("Futura", Font.PLAIN, 20));
		lblPassword.setBounds(120, 534, 224, 33);
		panel.add(lblPassword, JLayeredPane.PALETTE_LAYER);
		
		JLabel lblUsername = new JLabel("Username");
		lblUsername.setHorizontalAlignment(SwingConstants.CENTER);
		lblUsername.setFont(new Font("Futura", Font.PLAIN, 20));
		lblUsername.setBounds(120, 437, 224, 31);
		panel.add(lblUsername, JLayeredPane.PALETTE_LAYER);
		
		JLabel lblChooseAvatar = new JLabel("Choose Avatar");
		lblChooseAvatar.setHorizontalAlignment(SwingConstants.CENTER);
		lblChooseAvatar.setFont(new Font("Futura", Font.PLAIN, 20));
		lblChooseAvatar.setBounds(500, 438, 224, 31);
		
		panel.add(lblChooseAvatar, JLayeredPane.PALETTE_LAYER);
		
		userNameField = new JTextField();
		userNameField.setBounds(83, 480, 301, 42);
		panel.add(userNameField, JLayeredPane.PALETTE_LAYER);
		userNameField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setColumns(10);
		passwordField.setBounds(83, 579, 301, 42);
		panel.add(passwordField, JLayeredPane.PALETTE_LAYER);
		
		JButton btnLogin = new JButton("Log in");
		btnLogin.setFont(new Font("Futura", Font.PLAIN, 18));
		btnLogin.setBounds(83, 634, 117, 42);
		panel.add(btnLogin, JLayeredPane.PALETTE_LAYER);
		btnLogin.addActionListener(_ -> engine.login(userNameField.getText(), passwordField.getText(), this));
		
			
			
		
		
		
		JButton btnRegister = new JButton("Register");
		btnRegister.setFont(new Font("Futura", Font.PLAIN, 18));
		btnRegister.setBounds(267, 634, 117, 44);
		panel.add(btnRegister, JLayeredPane.PALETTE_LAYER);
		btnRegister.addActionListener(_ -> engine.register(userNameField.getText(), passwordField.getText(), this));
		
		
		JButton btnAvatar1 = new JButton();
		btnAvatar1.setBounds(438, 481, 140, 109);
		btnAvatar1.setIcon(new ImageIcon(new ImageIcon("data/images/1.png")
                                             .getImage()
                                             .getScaledInstance(140, 109, java.awt.Image.SCALE_SMOOTH)));
		panel.add(btnAvatar1, JLayeredPane.PALETTE_LAYER);
		btnAvatar1.addActionListener(_ -> engine.setAvatar(1));
		
		JButton btnAvatar2 = new JButton("avatar2");
		btnAvatar2.setBounds(644, 481, 140, 109);
		btnAvatar2.setIcon(new ImageIcon(new ImageIcon("data/images/2.png")
                .getImage()
                .getScaledInstance(140, 109, java.awt.Image.SCALE_SMOOTH)));
		panel.add(btnAvatar2, JLayeredPane.PALETTE_LAYER);
		btnAvatar2.addActionListener(_ -> engine.setAvatar(2));
		
		JButton btnAvatar3 = new JButton("avatar3");
		btnAvatar3.setBounds(438, 604, 140, 109);
		btnAvatar3.setIcon(new ImageIcon(new ImageIcon("data/images/3.png")
                .getImage()
                .getScaledInstance(140, 109, java.awt.Image.SCALE_SMOOTH)));
		panel.add(btnAvatar3, JLayeredPane.PALETTE_LAYER);
		btnAvatar3.addActionListener(_ -> engine.setAvatar(3));

		
		
		JButton btnAvatar4 = new JButton("avatar4");
		btnAvatar4.setBounds(644, 604, 140, 109);
		btnAvatar4.setIcon(new ImageIcon(new ImageIcon("data/images/4.png")
                .getImage()
                .getScaledInstance(140, 109, java.awt.Image.SCALE_SMOOTH)));
		panel.add(btnAvatar4, JLayeredPane.PALETTE_LAYER);
		btnAvatar4.addActionListener(_ -> engine.setAvatar(4));
		
		JButton btnScoreBoard = new JButton("View Scoreboard");
		btnScoreBoard.setFont(new Font("Futura", Font.PLAIN, 20));
		btnScoreBoard.setBounds(864, 447, 267, 266);
		btnScoreBoard.addActionListener(_ -> engine.showScoreBoard(this));
		
		panel.add(btnScoreBoard, JLayeredPane.PALETTE_LAYER );
		
		JLabel lblScoreBoard = new JLabel("Scoreboard");
		lblScoreBoard.setHorizontalAlignment(SwingConstants.CENTER);
		lblScoreBoard.setFont(new Font("Futura", Font.BOLD, 24));
		lblScoreBoard.setBounds(882, 338, 224, 50);
		panel.add(lblScoreBoard, JLayeredPane.PALETTE_LAYER);
		
		
		
	  
		
	
	}

	

	
	
}

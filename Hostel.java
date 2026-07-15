package com.InfoPlanet;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.*;
public class Hostel extends  JFrame  {
	private JPanel contentPane;
	private JTextField textField;
	private JPasswordField passwordField;
	private final JLabel lblNewLabel_1 = new JLabel("bmainimg");
   JFrame j;

   
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Hostel frame = new Hostel();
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
	public Hostel() {
		j=new JFrame();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(250, 100, 986, 674);
		setTitle("Login Form");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setBackground(Color.BLACK);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel.setBounds(640, 190, 154, 33);
		contentPane.add(lblNewLabel);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setForeground(Color.WHITE);
		lblPassword.setBackground(Color.GREEN);
		lblPassword.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblPassword.setBounds(640, 304, 191, 33);
		contentPane.add(lblPassword);
		
		textField = new JTextField();
		textField.setBounds(552, 233, 316, 39);
		contentPane.add(textField);
		textField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(552, 347, 316, 39);
		contentPane.add(passwordField);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String user=textField.getText();
				String pass=passwordField.getText();
				try{
					MainCon m = new MainCon();
					String query = "select * from login where Username = '"+user+"'and Password = '"+ pass +"'";
					ResultSet rs = m.s.executeQuery(query);
				if(rs.next())
				{
					setVisible(false);
					home ob=new home();
					ob.setVisible(true);
					JOptionPane.showMessageDialog(null, "Login Successfully!!");
				}
				else
				{
					JOptionPane.showMessageDialog(null, "Incorrect username or password");
					setVisible(false);
				}
				}
				catch(Exception e2)
				{
					e2.printStackTrace();
				}
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 22));
		btnNewButton.setBounds(627, 437, 145, 33);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("Welcome to Hostel!!!");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 28));
		lblNewLabel_2.setBounds(339, 61, 316, 39);
		contentPane.add(lblNewLabel_2);
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\backimg.png"));
		lblNewLabel_1.setBounds(-20, -11, 982, 698);
		contentPane.add(lblNewLabel_1);
	}
}

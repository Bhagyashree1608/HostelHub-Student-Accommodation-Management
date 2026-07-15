package com.InfoPlanet;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.awt.*;
import java.awt.event.ActionEvent;

public class NewStudent extends JFrame {

	private JPanel contentPane;
	 JTextField textField;
	 JTextField textField_1;
	 JTextField textField_2;
	 JTextField textField_7;
     JTextField textField_3;
	 JTextField textField_4;
     JTextField textField_5;
     JTextField textField_6;
     JButton btnNewButton;
     JComboBox comboBox ;
		
	/**
	 * Launch the application.
	 */
	 @SuppressWarnings("unchecked")
	
	 
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					NewStudent frame = new NewStudent();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public void clear()
	{
		textField.setText("");
		textField_1.setText("");
		textField_2.setText("");
		textField_3.setText("");
		textField_4.setText("");
		textField_5.setText("");
		textField_6.setText("");
		textField_7.setText("");
		textField.setText("");
		comboBox.removeAllItems();
		roomNumber();
		
	}
	@SuppressWarnings("unchecked")
	public  void roomNumber()
	{
		int i=0;
		try
		{
		  MainCon m=new MainCon();
		  ResultSet rs = m.s.executeQuery("select*from room where Activate='Activate' and RoomStatus='Not Booked'");
		  while(rs.next())
		  {
			  i=1;
			  comboBox.addItem(rs.getString(1));
		  }
		  if(i==0)
		  {
			  btnNewButton.setVisible(false);
			  JOptionPane.showMessageDialog(null,"All Rooms are already Booked");
			  setVisible(false);
		  }
		}
		catch(Exception e2)
		{
			e2.printStackTrace();
		}
	}

		public NewStudent() {
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(130, 50, 1200, 800);
		setTitle("New Student Admission");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 20, 147));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		JLabel lblNewLabel = new JLabel("Mobile Number");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel.setBounds(90, 37, 207, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1.setBounds(90, 111, 207, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Father Name");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_2.setBounds(90, 185, 207, 29);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Mother Name");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_3.setBounds(90, 259, 207, 29);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Email ID");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_4.setBounds(90, 333, 207, 29);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Permanent Address");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_5.setBounds(90, 407, 245, 29);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("College Name");
		lblNewLabel_6.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_6.setBounds(90, 481, 207, 29);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Aadhar Number(UNIQUE ID)");
		lblNewLabel_7.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_7.setBounds(88, 555, 325, 29);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Room Number");
		lblNewLabel_8.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_8.setBounds(90, 629, 207, 29);
		contentPane.add(lblNewLabel_8);
		
		textField = new JTextField();
		textField.setBounds(435, 37, 310, 29);
		contentPane.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(435, 111, 310, 29);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(435, 189, 310, 29);
		contentPane.add(textField_2);
		
		textField_7 = new JTextField();
		textField_7.setColumns(10);
		textField_7.setBounds(435, 559, 310, 29);
		contentPane.add(textField_7);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(435, 263, 310, 29);
		contentPane.add(textField_3);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(435, 337, 310, 29);
		contentPane.add(textField_4);
		
		textField_5 = new JTextField();
		textField_5.setColumns(10);
		textField_5.setBounds(435, 411, 310, 29);
		contentPane.add(textField_5);
		
		textField_6 = new JTextField();
		textField_6.setColumns(10);
		textField_6.setBounds(435, 481, 310, 29);
		contentPane.add(textField_6);
		
	    comboBox = new JComboBox();
		comboBox.setBounds(435, 629, 310, 29);
		contentPane.add(comboBox);
		roomNumber();
	    btnNewButton = new JButton("Save");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mno=textField.getText();
				String name=textField_1.getText();
				String fname=textField_2.getText();
				String mname=textField_3.getText();
				String eid=textField_4.getText();
				String ads=textField_5.getText();
				String cllg=textField_6.getText();
				String adhar=textField_7.getText();
				String rno = (String)comboBox.getSelectedItem();
				String status="Living"; 
				
				try {
					
					MainCon m=new MainCon();
					roomNumber();
					String str="insert into student values('"+mno+"','"+name+"','"+fname+"','"+mname+"','"+eid+"','"+ads+"','"+cllg+"','"+adhar+"','"+rno+"','"+status+"')";
					m.s.executeUpdate(str);
					JOptionPane.showMessageDialog(null,"Student Added Successfully !!");
					setVisible(false);
				}
				catch(Exception e1) 
				{
					e1.printStackTrace();
				}
			}
		});
		 
		
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnNewButton.setBounds(435, 703, 99, 29);
		contentPane.add(btnNewButton);
		
		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clear();
			}
		});
		btnClear.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnClear.setBounds(977, 703, 99, 29);
		contentPane.add(btnClear);
		
		JButton btnNewButton_1 = new JButton("X");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnNewButton_1.setBounds(1117, 10, 59, 29);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_9 = new JLabel("New label");
		lblNewLabel_9.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\Nstud.jpg"));
		lblNewLabel_9.setBounds(772, 37, 350, 604);
		contentPane.add(lblNewLabel_9);
		
		
	}
}

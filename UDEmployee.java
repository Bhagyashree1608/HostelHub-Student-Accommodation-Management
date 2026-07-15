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
import java.awt.event.ActionEvent;

public class UDEmployee extends JFrame {

	private JPanel contentPane;
    JTextField textFieldAddress;
	JTextField textFieldAadhar;
    JTextField textFieldEmail;
	JTextField textFieldMother;
    JTextField textFieldFather;
    JTextField textFieldName;
    JTextField textFieldMno;
	JTextField textFieldDes;
	JComboBox comboBox;
	JButton btnNewButton_1;
	JButton btnDelete ;
	JButton btnClear;
	JButton btnSearch;
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UDEmployee frame = new UDEmployee();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public void clear()
	{
		textFieldMno.setText("");
		textFieldName.setText("");
		textFieldFather.setText("");
		textFieldMother.setText("");
		textFieldEmail.setText("");
		textFieldAddress.setText("");
		textFieldAadhar.setText("");
		textFieldDes.setText("");
		comboBox.removeAllItems();
		
	}
	/**
	 * Create the frame.
	 */
	public UDEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(130, 0, 1200, 950);
		setTitle("Update and Delete Employee Data");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(152, 251, 152));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Mobile Number");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel.setBounds(78, 60, 207, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1.setBounds(78, 137, 207, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Father Name");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_2.setBounds(78, 214, 207, 29);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Mother Name");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_3.setBounds(78, 291, 207, 29);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Email ID");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_4.setBounds(78, 368, 207, 29);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Permanent Address");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_5.setBounds(78, 445, 245, 29);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_7 = new JLabel("Aadhar Number(UNIQUE ID)");
		lblNewLabel_7.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_7.setBounds(78, 522, 325, 29);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Designation");
		lblNewLabel_8.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_8.setBounds(78, 599, 207, 29);
		contentPane.add(lblNewLabel_8);
		
		JLabel lblNewLabel_8_1 = new JLabel("Working Status");
		lblNewLabel_8_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_8_1.setBounds(78, 676, 207, 29);
		contentPane.add(lblNewLabel_8_1);
		
		textFieldAddress = new JTextField();
		textFieldAddress.setColumns(10);
		textFieldAddress.setBounds(458, 445, 319, 29);
		contentPane.add(textFieldAddress);
		
		textFieldAadhar = new JTextField();
		textFieldAadhar.setColumns(10);
		textFieldAadhar.setBounds(458, 522, 319, 29);
		contentPane.add(textFieldAadhar);
		
		textFieldEmail = new JTextField();
		textFieldEmail.setColumns(10);
		textFieldEmail.setBounds(458, 356, 319, 29);
		contentPane.add(textFieldEmail);
		
		textFieldMother = new JTextField();
		textFieldMother.setColumns(10);
		textFieldMother.setBounds(458, 291, 319, 29);
		contentPane.add(textFieldMother);
		
		textFieldFather = new JTextField();
		textFieldFather.setColumns(10);
		textFieldFather.setBounds(458, 214, 319, 29);
		contentPane.add(textFieldFather);
		
		textFieldName = new JTextField();
		textFieldName.setColumns(10);
		textFieldName.setBounds(458, 137, 319, 29);
		contentPane.add(textFieldName);
		
		textFieldMno = new JTextField();
		textFieldMno.setColumns(10);
		textFieldMno.setBounds(458, 60, 319, 29);
		contentPane.add(textFieldMno);
		
		textFieldDes = new JTextField();
		textFieldDes.setColumns(10);
		textFieldDes.setBounds(458, 599, 319, 29);
		contentPane.add(textFieldDes);
		
		String str2 [] = {"Working","Not Working"};
	    comboBox = new JComboBox(str2);
	    comboBox.setFont(new Font("Times New Roman", Font.BOLD, 21));
		comboBox.setBounds(458, 676, 319, 29);
		contentPane.add(comboBox);
		
	    btnNewButton_1 = new JButton("Update");
	    btnNewButton_1.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		String mno=textFieldMno.getText();
	    		String name=textFieldName.getText();
	    		String fname=textFieldFather.getText();
	    		String mname=textFieldMother.getText();
	    		String email=textFieldEmail.getText();
	    		String ads=textFieldAddress.getText();
	    		String adhar=textFieldAadhar.getText();
	    		String des=textFieldDes.getText();
	    		String status= (String)comboBox.getSelectedItem();
	    		try
	    		{
	    			MainCon m= new MainCon();
	    			m.s.executeUpdate("update Employee set Name='"+name+"',Father='"+fname+"',Mother='"+mname+"',Email='"+email+"',Address='"+ads+"',Aadhar='"+adhar+"',status='"+status+"'where MobileNo='"+mno+"'");
	    			JOptionPane.showMessageDialog(null, "Succesfully Upadated!!");
	    			clear();
	    		}
	    		catch(Exception e1)
	    		{
	    			JOptionPane.showMessageDialog(null, e1);
	    		}
	    	}
	    	
	    });
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnNewButton_1.setBounds(402, 800, 141, 29);
		contentPane.add(btnNewButton_1);
		
	    btnDelete = new JButton("Delete");
	    btnDelete.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		String mno=textFieldMno.getText();
	    		try
	    		{
	    			MainCon m= new  MainCon();
	    			m.s.executeUpdate("delete from Employee where MobileNo='"+mno+"'");
	    			JOptionPane.showMessageDialog(null, "Succesfully Deleted!!");
	    	
	    		}
	    		catch(Exception e1) {
	    			JOptionPane.showMessageDialog(null, e1);
	    		}
	    	}
	    });
		btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnDelete.setBounds(656, 725, 99, 29);
		contentPane.add(btnDelete);
		
		btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clear();
			}
		});
		btnClear.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnClear.setBounds(957, 800, 99, 29);
		contentPane.add(btnClear);
		
		btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mno=textFieldMno.getText();
	    		String name=textFieldName.getText();
	    		String fname=textFieldFather.getText();
	    		String mname=textFieldMother.getText();
	    		String email=textFieldEmail.getText();
	    		String ads=textFieldAddress.getText();
	    		String adhar=textFieldAadhar.getText();
	    		String des=textFieldDes.getText();
	    		String status= (String)comboBox.getSelectedItem();
	    		try
	    		{
	    			MainCon m=new MainCon();
	    			
					ResultSet rs=m.s.executeQuery("select*from Employee where MobileNo='"+mno+"'");
					if(rs.next())
					{
						textFieldMno.setEditable(false);
						textFieldName.setText(rs.getString(2));
						textFieldFather.setText(rs.getString(3));
						textFieldMother.setText(rs.getString(4));
						textFieldEmail.setText(rs.getString(5));
						textFieldAddress.setText(rs.getString(6));
						textFieldAadhar.setText(rs.getString(7));
						textFieldDes.setText(rs.getString(8));
						if(rs.getString(9).equals("Working"))
						{
							comboBox.addItem("Working");
							comboBox.addItem("Not working");
						}
						else
						{
							comboBox.addItem("Working");
							comboBox.addItem("Not working");
						}
						
					}
					else
					{
						JOptionPane.showMessageDialog(null, "student does not Exist");
						clear();
					}
						}
	    		catch(Exception e1)
	    		{
	    			e1.printStackTrace();
	    		}
	    		
	    	}
				
			
		});
		btnSearch.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnSearch.setBounds(821, 60, 135, 29);
		contentPane.add(btnSearch);
		
		JButton btnNewButton = new JButton("X");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 26));
		btnNewButton.setBounds(1102, 10, 74, 39);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_6 = new JLabel("New label");
		lblNewLabel_6.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\WhatsApp Image 2023-07-16 at 16.50.47.jpg"));
		lblNewLabel_6.setBounds(805, 151, 371, 438);
		contentPane.add(lblNewLabel_6);
	}
}

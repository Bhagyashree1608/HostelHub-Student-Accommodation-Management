package com.InfoPlanet;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;



import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class UDStudent extends JFrame {

	private JPanel contentPane;
    JTextField textFieldCllg;
	JTextField textFieldAdhar;
    JTextField textFieldAddress;
    JTextField textFieldEmail;
    JTextField textFieldMother;
    JTextField textFieldFather;
	JTextField textFieldName;
    JTextField textFieldRno;
	JTextField textFieldMo;
	JButton btnSearch;
	JComboBox comboBox;
	JButton btnSave;
	JButton btnClear;
	JButton btnDelete;
	ResultSet rs;
	 
	/**
	 * Launch the application.
	 */
	public void clear()
	{
		textFieldMo.setText("");
		textFieldName.setText("");
		textFieldFather.setText("");
		textFieldMother.setText("");
		textFieldEmail.setText("");
		textFieldAddress.setText("");
		textFieldCllg.setText("");
		textFieldAdhar.setText("");
		textFieldRno.setText("");
		comboBox.removeAllItems();
		
	}
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UDStudent frame = new UDStudent();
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
	public UDStudent() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(140, 0, 1200, 950);
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.info);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Mobile Number");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel.setBounds(75, 65, 207, 29);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("X");
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 26));
		btnNewButton.setBounds(1102, 10, 74, 39);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1.setBounds(75, 139, 207, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Father Name");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_2.setBounds(75, 213, 207, 29);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Mother Name");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_3.setBounds(75, 287, 207, 29);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Email ID");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_4.setBounds(75, 361, 207, 29);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Permanent Address");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_5.setBounds(75, 435, 245, 29);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("College Name");
		lblNewLabel_6.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_6.setBounds(75, 509, 207, 29);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Aadhar Number(UNIQUE ID)");
		lblNewLabel_7.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_7.setBounds(75, 583, 325, 29);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Room Number");
		lblNewLabel_8.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_8.setBounds(75, 657, 207, 29);
		contentPane.add(lblNewLabel_8);
		
		JLabel lblNewLabel_8_1 = new JLabel("Living Status");
		lblNewLabel_8_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_8_1.setBounds(75, 731, 207, 29);
		contentPane.add(lblNewLabel_8_1);
		
	    btnSave = new JButton("Update");
	    btnSave.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		String mno=textFieldMo.getText();
	    		String name=textFieldName.getText();
	    		String fname=textFieldFather.getText();
	    		String mname=textFieldMother.getText();
	    		String email=textFieldEmail.getText();
	    		String ads=textFieldAddress.getText();
	    		String cllg=textFieldCllg.getText();
	    		String adhar=textFieldAdhar.getText();
	    		String rno=textFieldRno.getText();
	    		String status= (String)comboBox.getSelectedItem();
	    		try
	    		{
	    			MainCon m= new MainCon();
	    			if(status.equals("Living"))
	    			{
	    				String Str = "update room SET RoomStatus='Booked' where RoomNumber='"+rno+"'";
						m.s.executeUpdate(Str);
	    			}
	    			else
	    			{
	    				String Str = "update room SET RoomStatus='Not Booked' where RoomNumber='"+rno+"'";
					    m.s.executeUpdate(Str);
						
	    			}
	    			m.s.executeUpdate("update student set Name='"+name+"',Father='"+fname+"',Mother='"+mname+"',EmailID='"+email+"',Address='"+ads+"',College='"+cllg+"',Aadhar='"+adhar+"',status='"+status+"'where MobileNo='"+mno+"'");
	    			JOptionPane.showMessageDialog(null, "Succesfully Upadated!!");
	    			clear();
	    		}
	    		catch(Exception e1)
	    		{
	    			JOptionPane.showMessageDialog(null, e1);
	    		}
	    	}
	    });
		btnSave.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnSave.setBounds(381, 819, 135, 29);
		contentPane.add(btnSave);
		
	    btnClear = new JButton("Clear");
	    btnClear.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		clear();
	    	}
	    	
	    });
		btnClear.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnClear.setBounds(974, 819, 118, 29);
		contentPane.add(btnClear);
		
	    btnDelete = new JButton("Delete");
	    btnDelete.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		String mno=textFieldMo.getText();
	    		String rno=textFieldRno.getText();
	    		try
	    		{
	    			MainCon m= new  MainCon();
	    			m.s.executeUpdate("delete from student where MobileNo='"+mno+"'");
	    			m.s.executeUpdate("update room set RoomStatus='Not Booked' where RoomNumber='"+rno+"'");
	    			JOptionPane.showMessageDialog(null, "Succesfully Deleted!!");
	    	
	    		}
	    		catch(Exception e1) {
	    			JOptionPane.showMessageDialog(null, e1);
	    		}
	    	}
	    });
		btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnDelete.setBounds(686, 819, 126, 29);
		setTitle("Upadate and Delete Student Data");
		contentPane.add(btnDelete);
		
		textFieldCllg = new JTextField();
		textFieldCllg.setColumns(10);
		textFieldCllg.setBounds(434, 513, 319, 29);
		contentPane.add(textFieldCllg);
		
		textFieldAdhar = new JTextField();
		textFieldAdhar.setColumns(10);
		textFieldAdhar.setBounds(434, 587, 319, 29);
		contentPane.add(textFieldAdhar);
		
		textFieldAddress = new JTextField();
		textFieldAddress.setColumns(10);
		textFieldAddress.setBounds(434, 439, 319, 29);
		contentPane.add(textFieldAddress);
		
		textFieldEmail = new JTextField();
		textFieldEmail.setColumns(10);
		textFieldEmail.setBounds(434, 365, 317, 29);
		contentPane.add(textFieldEmail);
		
		textFieldMother = new JTextField();
		textFieldMother.setColumns(10);
		textFieldMother.setBounds(434, 291, 317, 29);
		contentPane.add(textFieldMother);
		
		textFieldFather = new JTextField();
		textFieldFather.setColumns(10);
		textFieldFather.setBounds(434, 217, 319, 29);
		contentPane.add(textFieldFather);
		
		textFieldName = new JTextField();
		textFieldName.setColumns(10);
		textFieldName.setBounds(434, 143, 319, 29);
		contentPane.add(textFieldName);
		
		textFieldRno = new JTextField();
		textFieldRno.setColumns(10);
		textFieldRno.setBounds(434, 661, 319, 29);
		contentPane.add(textFieldRno);
		
		textFieldMo = new JTextField();
		textFieldMo.setColumns(10);
		textFieldMo.setBounds(434, 69, 319, 29);
		contentPane.add(textFieldMo);
		
	    btnSearch = new JButton("Search");
	    btnSearch.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		String mno=textFieldMo.getText();
	    		String name=textFieldName.getText();
	    		String fname=textFieldFather.getText();
	    		String mname=textFieldMother.getText();
	    		String email=textFieldEmail.getText();
	    		String ads=textFieldAddress.getText();
	    		String cllg=textFieldCllg.getText();
	    		String adhar=textFieldAdhar.getText();
	    		String rno=textFieldRno.getText();
	    		String status= (String)comboBox.getSelectedItem();
	    		try
	    		{
	    			MainCon m=new MainCon();
	    			
					ResultSet rs=m.s.executeQuery("select*from student where MobileNo='"+mno+"'");
					if(rs.next())
					{
						textFieldMo.setEditable(false);
						textFieldName.setText(rs.getString(2));
						textFieldFather.setText(rs.getString(3));
						textFieldMother.setText(rs.getString(4));
						textFieldEmail.setText(rs.getString(5));
						textFieldAddress.setText(rs.getString(6));
						textFieldCllg.setText(rs.getString(7));
						textFieldAdhar.setText(rs.getString(8));
						textFieldRno.setText(rs.getString(9));
						textFieldRno.setEditable(false);
						if(rs.getString(10).equals("Living"))
						{
							comboBox.addItem("Living");
							comboBox.addItem("Leaved");
						}
						else
						{
							comboBox.addItem("Leaved");
							comboBox.addItem("Living");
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
		btnSearch.setBounds(841, 69, 135, 29);
		contentPane.add(btnSearch);
		
		String str2 [] = {"Living","Leaved"};
		comboBox = new JComboBox(str2);
		comboBox.setFont(new Font("Times New Roman", Font.BOLD, 21));
		comboBox.setBounds(434, 735, 319, 29);
		contentPane.add(comboBox);
		
		JLabel lblNewLabel_9 = new JLabel("New label");
		lblNewLabel_9.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\WhatsApp Image 2023-07-16 at 16.50.47.jpg"));
		lblNewLabel_9.setBounds(787, 199, 366, 393);
		contentPane.add(lblNewLabel_9);
	}

}

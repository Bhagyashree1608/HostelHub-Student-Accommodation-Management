package com.InfoPlanet;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSeparator;
import java.awt.Color;

import javax.sql.ConnectionEvent;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import javax.swing.JComboBox;
import javax.swing.SwingConstants;
public class ManageRoom extends JFrame {

	private JPanel contentPane;
	JTextField textField;
	JTextField textField_1;
	 JButton btnUpdate;
	 JButton btnDelete;
	 JButton btnSearch;
	 JButton btnNewButton; 
	 JComboBox comboBox ;
	 JComboBox comboBox_1;
	 private JTable table;
	public void clear()
	{
		textField.setText("");
		textField_1.setText("");
	    textField_1.setBackground(new JButton().getBackground());
	    textField_1.setBackground(new JButton().getForeground());
	    textField_1.setEditable(true);
	}
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManageRoom frame = new ManageRoom();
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
	public ManageRoom() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(0, 5, 1800, 900);
		setTitle("Manage Rooms");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 20, 147));
		contentPane.setForeground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("ADD NEW ROOM");
		lblNewLabel.setFont(new Font("Algerian", Font.BOLD, 26));
		lblNewLabel.setBounds(35, 20, 236, 40);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Room Number");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 22));
		lblNewLabel_1.setBounds(23, 87, 159, 32);
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(236, 87, 186, 34);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Room Availability");
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 22));
		lblNewLabel_1_1.setBounds(534, 87, 223, 32);
		contentPane.add(lblNewLabel_1_1);
		
		String str2 [] = {"Activate","Deactivate"};
		comboBox = new JComboBox(str2);
		comboBox.setBounds(752, 87, 159, 30);
		contentPane.add(comboBox);
		
		 btnNewButton = new JButton("Save");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String RoomNumber=textField.getText();
				String activate = (String)comboBox.getSelectedItem();
				String roomStatus="Not Booked";
				try {
					MainCon c = new MainCon();
					String Str = "insert into room values('"+RoomNumber+"','"+activate+"','"+roomStatus+"')";
					c.s.executeUpdate(Str);
					JOptionPane.showMessageDialog(null,"Room Added Successfully !!");
					setVisible(true);
				
				}catch(Exception a) {
					a.printStackTrace();
				}
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 22));
		btnNewButton.setBounds(970, 87, 85, 32);
		contentPane.add(btnNewButton);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(-11, 146, 1111, 2);
		contentPane.add(separator);
		
		JLabel lblNewLabel_2 = new JLabel("Update or Delete Room");
		lblNewLabel_2.setFont(new Font("Algerian", Font.BOLD, 26));
		lblNewLabel_2.setBounds(35, 158, 368, 48);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_1_2 = new JLabel("Room Number");
		lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.BOLD, 22));
		lblNewLabel_1_2.setBounds(23, 232, 159, 32);
		contentPane.add(lblNewLabel_1_2);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(236, 230, 186, 34);
		contentPane.add(textField_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Room Availability");
		lblNewLabel_1_1_1.setFont(new Font("Times New Roman", Font.BOLD, 22));
		lblNewLabel_1_1_1.setBounds(688, 232, 223, 32);
		contentPane.add(lblNewLabel_1_1_1);
		
		String str3 [] = {"Activate","Deactivate"};
		comboBox_1 = new JComboBox(str3);
		comboBox_1.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		comboBox_1.setBounds(896, 234, 159, 30);
		contentPane.add(comboBox_1);
		
		
		btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String RoomNumber=textField_1.getText();
				String activate = (String)comboBox_1.getSelectedItem();
				if( activate.equals("Activate"))
				{
				     	activate="Activate";
				}
				else
				{
					activate="Deactivate";
				}
				try
				{
					MainCon m=new MainCon();
					String Str = "update room SET Activate='"+activate+"' where RoomNumber='"+RoomNumber+"'";
					m.s.executeUpdate(Str);
					JOptionPane.showMessageDialog(null,"Room Updated Successfully !!");
					setVisible(true);
				}
				catch(Exception b)
				{
					b.printStackTrace();
				}
			}
		});
		btnUpdate.setFont(new Font("Times New Roman", Font.BOLD, 22));
		btnUpdate.setBounds(730, 300, 147, 32);
		contentPane.add(btnUpdate);
		
		btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Rno=textField_1.getText();
				try {
					MainCon m=new MainCon();
					
				m.s.executeUpdate("delete from room where RoomNumber='"+Rno+"'");
					JOptionPane.showMessageDialog(null,"Room Deleted Successfully !!");
					setVisible(true);
				}
				catch(Exception b)
				{
					JOptionPane.showMessageDialog(null, b);
				}
			}
		});
		btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 22));
		btnDelete.setBounds(926, 300, 147, 32);
		contentPane.add(btnDelete);
		
		btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
				String RoomNumber = textField_1.getText();
				int i = 0;
				try {
					MainCon c = new MainCon();
					ResultSet rs = c.s.executeQuery("select * from room where RoomNumber = '"+RoomNumber+"'");
					while(rs.next())
					{
						i=1;
						if(rs.getString(3).equals("Booked"))
						{
							JOptionPane.showMessageDialog(null, "This Room is Booked");
						}
						else
						{
							textField_1.setEditable(false);
							textField_1.setForeground(Color.red);
							textField_1.setBackground(Color.pink);
							if(comboBox_1.getSelectedItem().equals("Activate"))
							{
							  comboBox_1.setSelectedItem(true);
							}
							else
							{
								comboBox_1.setSelectedItem(false);
							}
							JOptionPane.showMessageDialog(null, "This Room is Not Booked");
						}
					}
					if(i==0)
					{
						JOptionPane.showMessageDialog(null, "Room Number Does Not Exist");
					}
					
				}catch(Exception ae) {
					ae.printStackTrace();
				}
			}
		});
		btnSearch.setFont(new Font("Times New Roman", Font.BOLD, 22));
		btnSearch.setBounds(494, 232, 147, 32);
		contentPane.add(btnSearch);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(45, 387, 74, -10);
		contentPane.add(separator_1);
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setBounds(-11, 375, 1120, 2);
		contentPane.add(separator_2);
		
		JLabel lblAllRooms = new JLabel("ALL ROOMS");
		lblAllRooms.setForeground(new Color(0, 0, 0));
		lblAllRooms.setBackground(new Color(255, 192, 203));
		lblAllRooms.setFont(new Font("Algerian", Font.BOLD, 26));
		lblAllRooms.setBounds(488, 402, 202, 40);
		contentPane.add(lblAllRooms);
		
		JLabel lblNewLabel_3 = new JLabel("New label");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\manageRoom.jpg"));
		lblNewLabel_3.setBounds(1110, 49, 420, 328);
		contentPane.add(lblNewLabel_3);
		
		JButton btnNewButton_1 = new JButton("X");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				
			}
		});
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 26));
		btnNewButton_1.setBounds(1456, 0, 74, 39);
		contentPane.add(btnNewButton_1);
		
		table = new JTable();
		table.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		table.setBounds(115, 479, 900, 316);
		contentPane.add(table);
		
		JButton btnShowRooms = new JButton("Show Rooms");
		btnShowRooms.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					MainCon c=new MainCon();
					String query="Select * from room";
					ResultSet rs=c.s.executeQuery(query);
					ResultSetMetaData rsmd=rs.getMetaData();
					DefaultTableModel model=(DefaultTableModel) table.getModel();
					int cols=rsmd.getColumnCount();
					String [] colsname=new String[cols];
					for(int i=0;i<cols;i++)
						colsname[i]=rsmd.getColumnName(i+1);
					model.setColumnIdentifiers(colsname);
					String Room_no,Activate,Room_status;
					while(rs.next()) {
						Room_no=rs.getString(1);
						Activate=rs.getString(2);
						Room_status=rs.getString(3);
						
						String [] row= {Room_no,Activate,Room_status};
						model.addRow(row);
						
						
					}
					
					
			}
				catch(Exception ex) {
					ex.printStackTrace();
				}
			}
			
		});
		btnShowRooms.setFont(new Font("Times New Roman", Font.BOLD, 22));
		btnShowRooms.setBounds(1117, 757, 165, 32);
		contentPane.add(btnShowRooms);
		
		JLabel lblNewLabel_4 = new JLabel("Room Number");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setBounds(115, 456, 267, 23);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_4_1 = new JLabel("Activate");
		lblNewLabel_4_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_4_1.setBounds(392, 452, 331, 23);
		contentPane.add(lblNewLabel_4_1);
		
		JLabel lblNewLabel_4_2 = new JLabel("Room Status");
		lblNewLabel_4_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4_2.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_4_2.setBounds(748, 452, 267, 23);
		contentPane.add(lblNewLabel_4_2);
		

		
	}
}


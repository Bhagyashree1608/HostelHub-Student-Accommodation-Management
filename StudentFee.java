package com.InfoPlanet;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionEvent;
import javax.swing.JSeparator;
import javax.swing.UIManager;
import javax.swing.JScrollPane;

public class StudentFee extends JFrame {

	private JPanel contentPane;
	 JTextField textField;
	 JTextField textField_1;
	 JTextField textField_2;
	 JTextField textField_3;
	 JTextField textField_4;
     JTextField textField_5;
     JButton btnNewButton_1;
     private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentFee frame = new StudentFee();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void clear() {
		textField.setText("");
		textField_1.setText("");
		textField_2.setText("");
		textField_3.setText("");
		textField_4.setText("");
		textField_5.setText("");
		
		
	}
	/**
	 * Create the frame.
	 */
	public StudentFee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 0, 1200, 950);
		setTitle("Student Fee");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(176, 224, 230));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Mobile Number");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel.setBounds(43, 43, 207, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1.setBounds(43, 118, 207, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_4 = new JLabel("Email ID");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_4.setBounds(43, 193, 207, 29);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_8 = new JLabel("Room Number");
		lblNewLabel_8.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_8.setBounds(43, 268, 207, 29);
		contentPane.add(lblNewLabel_8);
		
		JLabel lblNewLabel_1_1 = new JLabel("Month");
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1_1.setBounds(43, 343, 207, 29);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Amount to be pay");
		lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1_2.setBounds(43, 418, 207, 29);
		contentPane.add(lblNewLabel_1_2);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(349, 47, 319, 29);
		contentPane.add(textField);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mobile=textField.getText();
				String month=textField_4.getText();
				SimpleDateFormat dformat=new SimpleDateFormat("MMM-yyyy");
				Date date=new Date();
				String mnt=dformat.format(date);
				try
				{
					MainCon m=  new MainCon();
					String str="select* from student where MobileNo='"+mobile+"'";
					ResultSet rs = m.s.executeQuery(str);
					
					if(rs.next())
					{
						textField.setEditable(false);
						textField_1.setText(rs.getString(2));
						textField_2.setText(rs.getString(5));
						textField_3.setText(rs.getString(9));
						textField_4.setText(mnt);
						textField_5.setText("10000");
					}
					else
					{
						JOptionPane.showMessageDialog(null, "Student Does not Exist");
					}
					ResultSet rs1=m.s.executeQuery("select*from fee inner join Student where fee.month='"+mnt+"'and fee.MobileNo='"+mobile+"'and student.MobileNo='"+mobile+"'");
					if(rs1.next())
					{
						btnNewButton_1 .setVisible(false);
						  
						  JOptionPane.showMessageDialog(null, "Payment is already done");
					}
				}
				catch(Exception e5)
				{
					JOptionPane.showMessageDialog(null, e5);
				}
			
					}
			
		});
		btnSearch.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnSearch.setBounds(731, 47, 135, 29);
		contentPane.add(btnSearch);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(349, 122, 319, 29);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(349, 193, 319, 29);
		contentPane.add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(349, 268, 319, 29);
		contentPane.add(textField_3);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(349, 343, 319, 29);
		contentPane.add(textField_4);
		
		textField_5 = new JTextField();
		textField_5.setColumns(10);
		textField_5.setBounds(349, 427, 319, 29);
		contentPane.add(textField_5);
		
		 btnNewButton_1 = new JButton("Save");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mno=textField.getText();
        		String name=textField_1.getText();
        		String email=textField_2.getText();
        		String rno=textField_3.getText();
        		String month=textField_4.getText();
        		String pay=textField_5.getText();
        		try {
        			MainCon m=new MainCon();
        			String str="insert into fee values('"+mno+"','"+name+"','"+email+"','"+rno+"','"+month+"','"+pay+"')";
        			m.s.executeUpdate(str);
        			JOptionPane.showMessageDialog(null, "Payment Done Successfully!!");
        			setVisible(false);
        		}
        		catch(Exception e4)
        		{
        		  e4.printStackTrace();
        		}
			}
		});
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnNewButton_1.setBounds(349, 517, 99, 29);
		contentPane.add(btnNewButton_1);
		
		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clear();
			}
		});
		btnClear.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnClear.setBounds(767, 517, 99, 29);
		contentPane.add(btnClear);
		
		JButton btnNewButton = new JButton("X");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 26));
		btnNewButton.setBounds(1102, 10, 74, 39);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\sFees.jpg"));
		lblNewLabel_2.setBounds(725, 118, 451, 299);
		contentPane.add(lblNewLabel_2);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(43, 568, 963, 301);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		JButton btnFeeDetails = new JButton("Fee Details");
		btnFeeDetails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String MobileNo=textField.getText();		
						try {
					MainCon c=new MainCon();
					String query="Select * from fee where MobileNo='"+MobileNo+"'";
					ResultSet rs=c.s.executeQuery(query);
					ResultSetMetaData rsmd=rs.getMetaData();
					DefaultTableModel model=(DefaultTableModel) table.getModel();
					int cols=rsmd.getColumnCount();
					String [] colsname=new String[cols];
					for(int i=0;i<cols;i++)
						colsname[i]=rsmd.getColumnName(i+1);
					model.setColumnIdentifiers(colsname);
					String Mob_no,Name,email,room_no,month,amount;
					while(rs.next()) {
						Mob_no=rs.getString(1);
						Name=rs.getString(2);
			            email=rs.getString(3);
			            room_no=rs.getString(4);
			            month=rs.getString(5);
			            amount=rs.getString(6);
						
						String [] row= {Mob_no,Name,email,room_no,month,amount};
						model.addRow(row);
						
					}
					
					
			}
				catch(Exception ex) {
					ex.printStackTrace();
				}
			
			}
		});
		btnFeeDetails.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnFeeDetails.setBounds(1016, 840, 160, 29);
		contentPane.add(btnFeeDetails);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(new Color(0, 0, 0));
		separator.setBackground(new Color(0, 0, 0));
		separator.setBounds(10, 556, 1176, 2);
		contentPane.add(separator);
	}
}

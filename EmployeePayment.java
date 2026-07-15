package com.InfoPlanet;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import java.util.Date;
import javax.swing.JSeparator;
import javax.swing.JScrollPane;
import java.awt.SystemColor;
public class EmployeePayment extends JFrame {

	private JPanel contentPane;
    JTextField textField;
    JTextField textField_1;
    JTextField textField_2;
    JTextField textField_3;
    JTextField textField_4;
    JTextField textField_5;
    JButton btnSave;
	JButton btnClear;
	JButton btnSearch ;
	private JSeparator separator;
	private JTable table;
	private JButton btnPaymentDetails;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public void clear() {
		textField.setText("");
		textField_1.setText("");
		textField_2.setText("");
		textField_3.setText("");
		textField_4.setText("");
		textField_5.setText("");
	}
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EmployeePayment frame = new EmployeePayment();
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
	public EmployeePayment() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 0, 1300, 950);
		setTitle("Employee Payment");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Mobile Number");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel.setBounds(49, 47, 207, 29);
		contentPane.add(lblNewLabel);
		
	    btnSearch = new JButton("Search");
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
					String str="select* from employee where MobileNo='"+mobile+"'";
					ResultSet rs = m.s.executeQuery(str);
					
					if(rs.next())
					{
						textField.setEditable(false);
						textField_1.setText(rs.getString(2));
						textField_2.setText(rs.getString(5));
						textField_3.setText(rs.getString(8));
						textField_4.setText(mnt);
						textField_5.setText("10000");
					}
					else
					{
						JOptionPane.showMessageDialog(null, "Employee Does not Exist");
					}
					ResultSet rs1=m.s.executeQuery("select*from payment inner join Employee where payment.month='"+mnt+"'and payment.MobileNo='"+mobile+"'and Employee.MobileNo='"+mobile+"'");
					if(rs1.next())
					{
						  btnSave.setVisible(false);
						  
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
		btnSearch.setBounds(753, 47, 157, 29);
		contentPane.add(btnSearch);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1.setBackground(new Color(255, 192, 203));
		lblNewLabel_1.setBounds(49, 121, 207, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_4 = new JLabel("Email ID");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_4.setBounds(49, 195, 207, 29);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_3_1 = new JLabel("Designation");
		lblNewLabel_3_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_3_1.setBounds(49, 269, 207, 29);
		contentPane.add(lblNewLabel_3_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Month");
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1_1.setBounds(49, 343, 207, 29);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_5 = new JLabel("Payment Amount");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_5.setBounds(49, 417, 245, 29);
		contentPane.add(lblNewLabel_5);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(398, 47, 319, 29);
		contentPane.add(textField);
		
		JButton btnNewButton = new JButton("X");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 26));
		btnNewButton.setBounds(1202, 10, 74, 39);
		contentPane.add(btnNewButton);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(398, 121, 319, 29);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(398, 195, 319, 29);
		contentPane.add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(398, 269, 319, 29);
		contentPane.add(textField_3);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(398, 343, 319, 29);
		contentPane.add(textField_4);
		
		textField_5 = new JTextField();
		textField_5.setColumns(10);
		textField_5.setBounds(398, 417, 319, 29);
		contentPane.add(textField_5);
		
        btnSave = new JButton("Save");
        btnSave.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String mno=textField.getText();
        		String name=textField_1.getText();
        		String email=textField_2.getText();
        		String des=textField_3.getText();
        		String month=textField_4.getText();
        		String pay=textField_5.getText();
        		try {
        			MainCon m=new MainCon();
        			String str="insert into payment values('"+mno+"','"+name+"','"+email+"','"+des+"','"+month+"','"+pay+"')";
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
		btnSave.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnSave.setBounds(398, 498, 99, 29);
		contentPane.add(btnSave);
		
		btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clear();
			}
		});
		btnClear.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnClear.setBounds(925, 498, 99, 29);
		contentPane.add(btnClear);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\EPayment.jpg"));
		lblNewLabel_2.setBounds(727, 86, 534, 346);
		contentPane.add(lblNewLabel_2);
		
		separator = new JSeparator();
		separator.setForeground(Color.BLACK);
		separator.setBackground(Color.BLACK);
		separator.setBounds(0, 552, 1286, 2);
		contentPane.add(separator);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(64, 584, 976, 291);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		btnPaymentDetails = new JButton("Payment Details");
		btnPaymentDetails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String MobileNo=textField.getText();		
				try {
			MainCon c=new MainCon();
			String query="Select * from payment where MobileNo='"+MobileNo+"'";
			ResultSet rs=c.s.executeQuery(query);
			ResultSetMetaData rsmd=rs.getMetaData();
			DefaultTableModel model=(DefaultTableModel) table.getModel();
			int cols=rsmd.getColumnCount();
			String [] colsname=new String[cols];
			for(int i=0;i<cols;i++)
				colsname[i]=rsmd.getColumnName(i+1);
			model.setColumnIdentifiers(colsname);
			String Mob_no,Name,email,Designation,month,amount;
			while(rs.next()) {
				Mob_no=rs.getString(1);
				Name=rs.getString(2);
	            email=rs.getString(3);
	            Designation=rs.getString(4);
	            month=rs.getString(5);
	            amount=rs.getString(6);
				
				String [] row= {Mob_no,Name,email,Designation,month,amount};
				model.addRow(row);
				
			}
			
			
	}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	
			}
		});
		btnPaymentDetails.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnPaymentDetails.setBounds(1050, 845, 211, 29);
		contentPane.add(btnPaymentDetails);
		
		
	}
}

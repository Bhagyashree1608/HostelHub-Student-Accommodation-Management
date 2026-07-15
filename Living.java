package com.InfoPlanet;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;

public class Living extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Living frame = new Living();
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
	public Living() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(10, 50, 1500, 800);
		setTitle("Living Students");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(139, 0, 139));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("X");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 24));
		btnNewButton.setBounds(1391, 10, 85, 37);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("LIVING STUDENT DETAILS");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					MainCon c=new MainCon();
					String query="Select * from student where status='Living'";
					ResultSet rs=c.s.executeQuery(query);
					ResultSetMetaData rsmd=rs.getMetaData();
					DefaultTableModel model=(DefaultTableModel) table.getModel();
					int cols=rsmd.getColumnCount();
					String [] colsname=new String[cols];
					for(int i=0;i<cols;i++)
						colsname[i]=rsmd.getColumnName(i+1);
					model.setColumnIdentifiers(colsname);
					String Mob_no,Name,Father_name,Mother_name,email,add,clg,adhar,room_no,status;
					while(rs.next()) {
						Mob_no=rs.getString(1);
						Name=rs.getString(2);
					 Father_name=rs.getString(3);
					 Mother_name=rs.getString(4);
			         email=rs.getString(5);
					 add=rs.getString(6);
					 clg=rs.getString(7);
					 adhar=rs.getString(8);
					 room_no=rs.getString(9);
					 status=rs.getString(10);
						
						String [] row= {Mob_no,Name,Father_name,Mother_name,email,add,clg,adhar,room_no,status};
						model.addRow(row);
						
					}
					
					
			}
				catch(Exception ex) {
					ex.printStackTrace();
				}
			}
			
		});
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBackground(new Color(0, 0, 0));
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 26));
		btnNewButton_1.setBounds(485, 37, 465, 56);
		contentPane.add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(119, 154, 1231, 461);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
	}

}

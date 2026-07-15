package com.InfoPlanet;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class home extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					home frame = new home();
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
	public home() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 0, 1500, 1000);
		setTitle("Menu Form ");
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		
		JLabel lblNewLabel_1 = new JLabel("NAVIGATION BAR");
		lblNewLabel_1.setFont(new Font("Algerian", Font.BOLD, 34));
		
		JButton btnNewButton = new JButton("Manage Room");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 btnNewButton.setForeground(Color.red);
				 ManageRoom m=new ManageRoom();
				 m.setVisible(true);
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnNewStudent = new JButton("New Student");
		btnNewStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnNewStudent.setForeground(Color.red);
				NewStudent n=new NewStudent();
				n.setVisible(true);
			}
		});
		btnNewStudent.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnUpdateDelete = new JButton("Update & Delete Students");
		btnUpdateDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnUpdateDelete.setForeground(Color.red);
				UDStudent s= new UDStudent();
				s.setVisible(true);
			}
		});
		btnUpdateDelete.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnStudentFees = new JButton("Student Fees");
		btnStudentFees.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnStudentFees.setForeground(Color.red);
				StudentFee s= new StudentFee();
				s.setVisible(true);
			}
		});
		btnStudentFees.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnAllStudentLiving = new JButton("All Student Living");
		btnAllStudentLiving.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnAllStudentLiving.setForeground(Color.red);
				Living l=new Living();
				l.setVisible(true);
			}
		});
		btnAllStudentLiving.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnLeavedStudents = new JButton("Leaved Students");
		btnLeavedStudents.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 btnLeavedStudents.setForeground(Color.red);
				 Leaved l=new Leaved();
				 l.setVisible(true);
			}
		});
		btnLeavedStudents.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnNewEmployee = new JButton("New Employee");
		btnNewEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnNewEmployee.setForeground(Color.red);
				NewEmployee n= new NewEmployee();
				n.setVisible(true);	
			}
		});
		btnNewEmployee.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnUpdateDelete_1 = new JButton("Update & Delete Employee");
		btnUpdateDelete_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnUpdateDelete_1.setForeground(Color.red);
				UDEmployee u=new UDEmployee();
				u.setVisible(true);
			}
		});
		btnUpdateDelete_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnEmployeePayment = new JButton("Employee Payment");
		btnEmployeePayment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnEmployeePayment.setForeground(Color.red);
				EmployeePayment e1 =new EmployeePayment();
				e1.setVisible(true);
			}
		});
		btnEmployeePayment.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnAllEmployeeWorking = new JButton("All Employee Working");
		btnAllEmployeeWorking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnAllEmployeeWorking.setForeground(Color.red);
				Working w=new Working();
				w.setVisible(true);
			}
		});
		btnAllEmployeeWorking.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JButton btnLeavedEmployee = new JButton("Leaved Employee");
		btnLeavedEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnLeavedEmployee.setForeground(Color.red);
				NotWorking nw= new NotWorking();
				nw.setVisible(true);
			}
		});
		btnLeavedEmployee.setFont(new Font("Times New Roman", Font.BOLD, 20));
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\mista\\OneDrive\\Pictures\\Screenshots\\back2.png"));
		
		JButton btnNewButton_1 = new JButton("Shut down");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a=JOptionPane.showConfirmDialog(null,"Do you really want to Shut down?","select",JOptionPane.YES_NO_OPTION);
				if(a==0)
				{
				   Runtime r=Runtime.getRuntime();
				   try
				   {
					  Process proc=r.exec("shutdown -s -t 0") ;
				    }
				   catch(Exception e1)
				   {
					   JOptionPane.showMessageDialog(null, e);
				   }
				}
					}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		
		JButton btnNewButton_1_1 = new JButton("Exit");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a=JOptionPane.showConfirmDialog(null,"Do you really want to Exit?","select",JOptionPane.YES_NO_OPTION);
				if(a==0)
				{
					System.exit(0);
				}
			}
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		
		JButton btnNewButton_1_2 = new JButton("Log Out");
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a=JOptionPane.showConfirmDialog(null,"Do you really want to Log Out?","select",JOptionPane.YES_NO_OPTION);
				if(a==0)
				{
				Hostel h=new Hostel	();
				h.setVisible(true);
		
			}
			}
		});
		btnNewButton_1_2.setFont(new Font("Tahoma", Font.BOLD, 16));
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(48)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnNewStudent, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnUpdateDelete, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnStudentFees, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnAllStudentLiving, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnLeavedStudents, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnNewEmployee, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnUpdateDelete_1, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnEmployeePayment, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnAllEmployeeWorking, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnLeavedEmployee, GroupLayout.PREFERRED_SIZE, 277, GroupLayout.PREFERRED_SIZE))
							.addGap(128)
							.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 1040, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 314, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addComponent(btnNewButton_1_2, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(btnNewButton_1_1, GroupLayout.PREFERRED_SIZE, 94, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(btnNewButton_1)
							.addGap(23))))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(34)
							.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
							.addComponent(btnNewButton_1_2, GroupLayout.PREFERRED_SIZE, 47, GroupLayout.PREFERRED_SIZE)
							.addComponent(btnNewButton_1_1, GroupLayout.PREFERRED_SIZE, 47, GroupLayout.PREFERRED_SIZE)
							.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 47, GroupLayout.PREFERRED_SIZE)))
					.addGap(3)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(38)
							.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(22)
							.addComponent(btnNewStudent, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(23)
							.addComponent(btnUpdateDelete, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(26)
							.addComponent(btnStudentFees, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(24)
							.addComponent(btnAllStudentLiving, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(23)
							.addComponent(btnLeavedStudents, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(30)
							.addComponent(btnNewEmployee, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(29)
							.addComponent(btnUpdateDelete_1, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(22)
							.addComponent(btnEmployeePayment, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(btnAllEmployeeWorking, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
							.addGap(27)
							.addComponent(btnLeavedEmployee, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE))
						.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 829, GroupLayout.PREFERRED_SIZE)))
		);
		contentPane.setLayout(gl_contentPane);
	}
}

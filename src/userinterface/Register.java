package userinterface;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.*;
import db.GetConnection;

public class Register extends JFrame{

	JLabel l1,l2,l3;
	JTextField t1,t2;
	JPasswordField t3;
	JButton b1,b2;

	public Register() {

		setLayout(new FlowLayout());

		l1=new JLabel("Username");
		l2=new JLabel("Email");
		l3=new JLabel("Password");

		t1=new JTextField(20);
		t2=new JTextField(20);
		t3=new JPasswordField(20);

		b1=new JButton("Register");
		b2=new JButton("Reset");

		add(l1); add(t1);
		add(l2); add(t2);
		add(l3); add(t3);
		add(b1); add(b2);

		b1.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				try {

					PreparedStatement ps=GetConnection.getConnection().prepareStatement("insert into users(username,email,password) values(?,?,?)");

					ps.setString(1,t1.getText());
					ps.setString(2,t2.getText());
					ps.setString(3,String.valueOf(t3.getPassword()));

					ps.executeUpdate();

					JOptionPane.showMessageDialog(null,"Registration Successful");

					dispose();
					new Login();

				} catch (SQLException e1) {
					e1.printStackTrace();
				}

			}
		});

		b2.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				t1.setText("");
				t2.setText("");
				t3.setText("");

			}
		});

		setSize(400,400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public static void main(String[] args) {
		new Register();
	}
}
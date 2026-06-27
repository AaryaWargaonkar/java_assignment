package userinterface;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;
import db.GetConnection;

public class Login extends JFrame{

	JLabel l1,l2;
	JTextField t1;
	JPasswordField t2;
	JButton b1,b2,b3;

	public Login() {

		setLayout(new FlowLayout());

		l1=new JLabel("Username");
		l2=new JLabel("Password");

		t1=new JTextField(20);
		t2=new JPasswordField(20);

		b1=new JButton("Login");
		b2=new JButton("Reset");
		b3=new JButton("Register");

		add(l1); add(t1);
		add(l2); add(t2);
		add(b1); add(b2); add(b3);

		b1.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				try {

					PreparedStatement ps=GetConnection.getConnection().prepareStatement("select * from users where username=? and password=?");

					ps.setString(1,t1.getText());
					ps.setString(2,String.valueOf(t2.getPassword()));

					ResultSet rs=ps.executeQuery();

					if(rs.next()) {

						JOptionPane.showMessageDialog(null,"Login Successful");

						dispose();
						new Dashboard();

					}else {

						JOptionPane.showMessageDialog(null,"Invalid Username or Password");

					}

				}catch(SQLException e1) {
					e1.printStackTrace();
				}

			}
		});

		b2.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				t1.setText("");
				t2.setText("");

			}
		});

		b3.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				dispose();
				new Register();

			}
		});

		setSize(700,500);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

	public static void main(String[] args) {

		new Login();

	}

}
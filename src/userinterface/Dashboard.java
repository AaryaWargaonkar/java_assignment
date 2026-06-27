package userinterface;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Dashboard extends JFrame{

	JMenuBar bar;
	JMenu file,student,help;
	JMenuItem logout,exit,manage,about;

	public Dashboard() {

		bar=new JMenuBar();

		file=new JMenu("File");
		student=new JMenu("Student");
		help=new JMenu("Help");

		logout=new JMenuItem("Logout");
		exit=new JMenuItem("Exit");
		manage=new JMenuItem("Manage");
		about=new JMenuItem("About");

		file.add(logout);
		file.add(exit);

		student.add(manage);

		help.add(about);

		bar.add(file);
		bar.add(student);
		bar.add(help);

		setJMenuBar(bar);

		manage.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				new StudentForm();

			}
		});

		logout.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				dispose();
				new Login();

			}
		});

		exit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				System.exit(0);

			}
		});

		about.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				JOptionPane.showMessageDialog(null,"System mdae for managing student records");

			}
		});

		setTitle("Dashboard");
		setSize(700,500);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

	public static void main(String[] args) {

		new Dashboard();

	}

}
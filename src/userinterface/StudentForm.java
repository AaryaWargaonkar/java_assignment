package userinterface;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import model.Students;
import operation.Operations;

public class StudentForm extends JFrame{

	JLabel l1,l2,l3,l4;
	JTextField t1,t2,t3,t4;
	JButton b1,b2,b3,b4,b5,b6;
	JTextArea area;
	JScrollPane pane;

	public StudentForm(){

		setLayout(new FlowLayout());

		l1=new JLabel("Student ID");
		l2=new JLabel("Name");
		l3=new JLabel("Course");
		l4=new JLabel("Mobile");

		t1=new JTextField(20);
		t2=new JTextField(20);
		t3=new JTextField(20);
		t4=new JTextField(20);

		area=new JTextArea(10,30);
		area.setEditable(false);
		pane=new JScrollPane(area);

		b1=new JButton("Insert");
		b2=new JButton("Update");
		b3=new JButton("Delete");
		b4=new JButton("Search");
		b5=new JButton("Display");
		b6=new JButton("Reset");

		add(l1); add(t1);
		add(l2); add(t2);
		add(l3); add(t3);
		add(l4); add(t4);

		add(b1);
		add(b2);
		add(b3);
		add(b4);
		add(b5);
		add(b6);
		add(pane);

		b1.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				Students s=new Students();

				s.setStudentId(Integer.parseInt(t1.getText()));
				s.setName(t2.getText());
				s.setCourse(t3.getText());
				s.setMobile(t4.getText());

				new Operations().insertStudent(s);

				JOptionPane.showMessageDialog(null,"Student Added");

			}
		});

		b2.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				Students s=new Students();

				s.setStudentId(Integer.parseInt(t1.getText()));
				s.setName(t2.getText());
				s.setCourse(t3.getText());
				s.setMobile(t4.getText());

				new Operations().updateStudent(s);

				JOptionPane.showMessageDialog(null,"Student Updated");

			}
		});

		b3.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				new Operations().deleteStudent(Integer.parseInt(t1.getText()));

				JOptionPane.showMessageDialog(null,"Student Deleted");

			}
		});

		b4.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				String result=new Operations().searchStudent(Integer.parseInt(t1.getText()));
				area.setText(result);

			}
		});

		b5.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				area.setText(new Operations().displayStudents());

			}
		});

		b6.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				t1.setText("");
				t2.setText("");
				t3.setText("");
				t4.setText("");
				area.setText("");

			}
		});

		setTitle("Student Form");
		setSize(700,500);
		setVisible(true);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	}

	public static void main(String[] args) {

		new StudentForm();

	}

}
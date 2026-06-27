package operation;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.GetConnection;
import model.Students;

public class Operations {

	public void insertStudent(Students s) {

		try {

			PreparedStatement ps = GetConnection.getConnection()
					.prepareStatement("insert into students values(?,?,?,?)");

			ps.setInt(1, s.getStudentId());
			ps.setString(2, s.getName());
			ps.setString(3, s.getCourse());
			ps.setString(4, s.getMobile());

			ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updateStudent(Students s) {

		try {

			PreparedStatement ps = GetConnection.getConnection()
					.prepareStatement("update students set name=?,course=?,mobile=? where student_id=?");

			ps.setString(1, s.getName());
			ps.setString(2, s.getCourse());
			ps.setString(3, s.getMobile());
			ps.setInt(4, s.getStudentId());

			ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void deleteStudent(int id) {

		try {

			PreparedStatement ps = GetConnection.getConnection()
					.prepareStatement("delete from students where student_id=?");

			ps.setInt(1, id);

			ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public String searchStudent(int id) {

		String data = "";

		try {

			PreparedStatement ps = GetConnection.getConnection()
					.prepareStatement("select * from students where student_id=?");

			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				data = "Student ID: " + rs.getInt("student_id")
						+ "\nname: " + rs.getString("name")
						+ "\ncourse: " + rs.getString("course")
						+ "\nmobile: " + rs.getString("mobile");

			} else {

				data = "Not availaable";

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return data;
	}

	public String displayStudents() {

		String data = "";

		try {

			PreparedStatement ps = GetConnection.getConnection()
					.prepareStatement("select * from students");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				data += "Student ID : " + rs.getInt("student_id")
						+ "\nnmae : " + rs.getString("name")
						+ "\ncourse : " + rs.getString("course")
						+ "\nmobile : " + rs.getString("mobile");
						

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return data;
	}

}
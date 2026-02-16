package dao;
import model.Student;
import util.DBConnection;

import java.sql.*;

public class StudentDAO {

    public String getstudentdetails() throws SQLException {

        Connection con = DBConnection.getConnection();
        String str = "select * from studentsdetails";
        PreparedStatement st = con.prepareStatement(str);
        ResultSet rs = st.executeQuery();
        StringBuilder result = new StringBuilder();
        while (rs.next()) {
//            System.out.println(rs.getString("Name")+" "+ rs.getInt("Age")+" "+rs.getString("Id")+" "
//            + rs.getString("Class"));
            result.append(rs.getString("Name")).append(" ").append(rs.getInt("Age")).append(" ").append(
                    rs.getString("Id")).append(" ").append(
                    rs.getString("Class")).append("\n");
        }
        con.close();
        return result.toString();
    }

    public String addstudents(Student student) throws SQLException {

        Connection con = DBConnection.getConnection();
        String str = "insert into studentsdetails values(?,?,?,?)";
        PreparedStatement st = con.prepareStatement(str);
        st.setString(1, student.getName());
        st.setInt(2, student.getAge());
        st.setString(3, student.getId());
        st.setString(4, student.getaClass());
        int val = st.executeUpdate();
        StringBuilder result = new StringBuilder();
        result.append(val);
        return result.toString();


    }

    public String searchId(String searchId) throws SQLException {


        Connection con = DBConnection.getConnection();
        String str = "select * from studentsdetails where Id = ? ";
        PreparedStatement st = con.prepareStatement(str);
        st.setString(1, searchId);
        ResultSet rs = st.executeQuery();
        StringBuilder result = new StringBuilder();

        boolean found = false;
        while (rs.next()) {
            found = true;
            result.append(rs.getString("Name")).append(" ").append(rs.getInt("Age")).append(" ").append(
                    rs.getString("Id")).append(" ").append(
                    rs.getString("Class")).append("\n");
        }
        if (!found) {
            System.out.println("Id not found");
        }

        con.close();
        return result.toString();

    }

    public String updateDetails(String Name, int Age, String Id, String aClass) throws SQLException {

        Connection con = DBConnection.getConnection();
        String str = "update studentsdetails set Name = ? , Age = ?, Class=? where Id = ? ";
        PreparedStatement st = con.prepareStatement(str);
        st.setString(1, Name);
        st.setInt(2, Age);
        st.setString(3, aClass);
        st.setString(4, Id);
        int val = st.executeUpdate();
        StringBuilder result = new StringBuilder();
        result.append(val);
        return result.toString();


    }

    public String DeleteRecord(String Id) throws SQLException {


        Connection con = DBConnection.getConnection();
        String str = "delete from studentsdetails where Id = ?";
        PreparedStatement st = con.prepareStatement(str);
        st.setString(1, Id);
        int val = st.executeUpdate();
        StringBuilder result = new StringBuilder();
        result.append(val);
        return result.toString();


    }
}
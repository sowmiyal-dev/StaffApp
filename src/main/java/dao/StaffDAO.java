package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Staffmodel;

public class StaffDAO {

    Dbconnection calldb = new Dbconnection();

    String insert = "insert into stafftable(staffid,staffname,staffrole,staffpassword,staffemail) values(?,?,?,?,?)";
    String check = "select * from stafftable where staffid=?";
    String login = "select * from stafftable where staffid=? and staffpassword=?";

    // checking the staff alreay here or not
    public boolean isStaffIdExist(String id) {
        boolean found = false;
        try {
            Connection conn = calldb.dbconnection();
            PreparedStatement ps = conn.prepareStatement(check);
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                found = true;
            }
            conn.close();
        } catch (Exception e) {
            System.out.println("check error : " + e.getMessage());
        }
        return found;
    }

    // insert the stsff details
    public int insertStaff(Staffmodel staff) {
        int row = 0;
        try {
            Connection conn = calldb.dbconnection();
            PreparedStatement ps = conn.prepareStatement(insert);
            ps.setString(1, staff.getStaffid());
            ps.setString(2, staff.getStaffname());
            ps.setString(3, staff.getStaffrole());
            ps.setString(4, staff.getStaffpassword());
            ps.setString(5, staff.getStaffemail());
            row = ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            System.out.println("insert error : " + e.getMessage());
        }
        return row;
    }

    // login select query
    public boolean loginCheck(String id, String password) {
        boolean status = false;
        try {
            Connection conn = calldb.dbconnection();
            PreparedStatement ps = conn.prepareStatement(login);
            ps.setString(1, id);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {  
                status = true;
            }
            conn.close();
        } catch (Exception e) {
            System.out.println("login error:"+ e.getMessage());
        }
        return status;
    }
}
package service;

import dao.StaffDAO;
import model.Staffmodel;

public class StaffService {

    StaffDAO staffdao = new StaffDAO();

    public String staffregisterlogic(Staffmodel staff) {
        String result = null;

        // unique staff id
        if (staffdao.isStaffIdExist(staff.getStaffid())) {
            result = "Staff ID already exist, try another id";
        } else {
            int row = staffdao.insertStaff(staff);
            if (row == 1) {
                result = "Staff register successfull";
            } else {
                result = "Registration failed";
            }
        }
        return result;
    }

    public String stafflogiclogin(Staffmodel staff) {
        String result = null;
        boolean ok = staffdao.loginCheck(staff.getStaffid(), staff.getStaffpassword());
        if (ok) {
            result = "Login Successful";
        } else {
            result = "Invalid Username or Password";
        }
        return result;
    }
}
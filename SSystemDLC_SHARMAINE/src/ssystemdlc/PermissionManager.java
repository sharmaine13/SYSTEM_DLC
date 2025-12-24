package ssystemdlc;

import ssystemdlc.panels.Home;

import javax.swing.JOptionPane;
import ssystemdlc.panels.Admin;
import ssystemdlc.panels.Student;
import ssystemdlc.panels.Teacher;

public class PermissionManager {
    public PermissionManager(){
        String role = Main.getUser().getRole();
        Home home;
        Admin admin;
        Teacher teacher;
        Student student;
        
        boolean intrusionDetected = new SecurityLayer().checkIntrution();
        
        if(intrusionDetected) System.exit(0);
        
        switch(role){
            case "student":
              student = new Student();
                student.setVisible(true);
                break;
            case "teacher":
                teacher = new Teacher();
                teacher.setVisible(true);
                break;
            case "admin":
                admin = new Admin();
                admin.setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid Role", "An error occured", JOptionPane.ERROR_MESSAGE);
        }
    }
}

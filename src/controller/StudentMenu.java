package controller;

import javax.swing.*;

public class StudentMenu {

    public static void showStudentMenu() {
        String options[] = {"Add student", "List students", "Update Student", "Delete Student", "Back to Main Menu"};
        int option;

        do {
            option = JOptionPane.showOptionDialog(null,
                    "Select an option:",
                    "Student gestion",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (option) {
                case 0: //submenu student
                    break;
                case 1: //submenu subject
                    break;
                case 2: //submenu enrollment
                    break;
                case 3:
                    break;
                case 4:
                case JOptionPane.CLOSED_OPTION:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option.");
                    break;
            }

        } while (option != 4 && option != JOptionPane.CLOSED_OPTION);
    }
}

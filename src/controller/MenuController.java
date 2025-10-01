package controller;

import javax.swing.*;

public class MenuController {

    public static void showMenu() {
        String options[] = {"Student gestion", "Subject gestion", "Enrollment gestion", "Exit program"};
        int option;

        do {
            option = JOptionPane.showOptionDialog(null,
                    "Select an option:",
                    "School gestion",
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
                case 3: //exit program
                case JOptionPane.CLOSED_OPTION:
                    JOptionPane.showMessageDialog(null, "See you!.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option.");
                    break;
            }

        } while (option != 3 && option != JOptionPane.CLOSED_OPTION);
    }

    public static void showStudentMenu() {
        String options[] = {"Add student", "List students", "Update Student", "Delete Student"};
        int option;

        do {
            option = JOptionPane.showOptionDialog(null,
                    "Select an option:",
                    "School gestion",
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
                case 3: //exit program
                case JOptionPane.CLOSED_OPTION:
                    JOptionPane.showMessageDialog(null, "See you!.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option.");
                    break;
            }

        } while (option != 3 && option != JOptionPane.CLOSED_OPTION);
    }
}





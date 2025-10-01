package controller;

import javax.swing.*;

import static controller.StudentMenu.showStudentMenu;

public class MenuController {

    public static void showMenu() {
        String options[] = {"Student gestion", "Subject gestion", "Enrollment gestion", "Professor gestion", "Exit program"};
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
                    showStudentMenu();
                    break;
                case 1: //submenu subject
                    showSubjectMenu();
                    break;
                case 2: //submenu enrollment
                    showEnrollmentMenu();
                    break;
                case 3: //professor submenu
                    showProfessorMenu();
                    break;
                case 4:
                case JOptionPane.CLOSED_OPTION:
                    JOptionPane.showMessageDialog(null, "See you!.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option.");
                    break;
            }

        } while (option != 4 && option != JOptionPane.CLOSED_OPTION);
    }



    public static void showSubjectMenu() {
        String options[] = {"Add Subject", "List subject", "Update Subject", "Delete subject", "Back to Main Menu"};
        int option;

        do {
            option = JOptionPane.showOptionDialog(null,
                    "Select an option:",
                    "Subject gestion",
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

    public static void showEnrollmentMenu() {
        String options[] = {"Add enrollment", "List enrollments", "Delete enrollment", "Back to Main Menu"};
        int option;

        do {
            option = JOptionPane.showOptionDialog(null,
                    "Select an option:",
                    "Enrollment gestion",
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

    public static void showProfessorMenu() {
        String options[] = {"Add professor", "List professor", "Delete professor", "Back to Main Menu"};
        int option;

        do {
            option = JOptionPane.showOptionDialog(null,
                    "Select an option:",
                    "Professor gestion",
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





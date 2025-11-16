package Utils;

import javax.swing.*;

public class CLIUtil {
    public static void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    public static String askForString(String message) {
        return JOptionPane.showInputDialog(null, message);
    }

    public static int askForInt(String message) {
        String input = askForString(message);
        if (input == null) {
            return 0; // Kembalikan 0 (atau -1) sebagai penanda 'batal'
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            showMessage("Input tidak valid! Harap masukkan angka.");
            return 0;
        }
    }
}
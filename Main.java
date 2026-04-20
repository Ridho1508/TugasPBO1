import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        // Input dialog
        String belajar = JOptionPane.showInputDialog("Anda sedang belajar apa?");

        // Output dialog
        JOptionPane.showMessageDialog(null, 
            "Belajar " + belajar + " sangat mudah");
    }
}
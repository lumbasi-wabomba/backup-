import javax.swing.JOptionPane;

public class ClientClass {
    public static void main(String[] args) {
        String inputStr;
        int age;

        inputStr = JOptionPane.showInputDialog(null, "Age:");

        try {
            age = Integer.parseInt(inputStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

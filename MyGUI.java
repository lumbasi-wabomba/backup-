import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyGUI {
    public static void main(String args[] ){
        JFrame myWindow = new JFrame();

        myWindow.setTitle("My Application");
        myWindow.setSize(400, 400);
        myWindow.setVisible(true);

        Container cp = myWindow.getContentPane();
        cp.setLayout(new FlowLayout());

        JButton OK, Cancel, exit;
        JLabel message;

        message = new JLabel("Click a button ");
        message.setFont(new Font("Arial", Font.PLAIN, 16));
        OK = new JButton("OK");
        Cancel = new JButton("Cancel");

        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                JButton clickedButton = (JButton) e.getSource();
                String buttonText = clickedButton.getText();
                message.setText(buttonText);
            }
        };
        OK.addActionListener(listener);
        Cancel.addActionListener(listener);

        cp.add(OK);
        cp.add(Cancel);
        cp.add(message);
        

    }
}

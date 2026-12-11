import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditProducerListener implements ActionListener {
    EditProducerWindow window;

    public EditProducerListener(EditProducerWindow window){
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            Producer producer = window.producer;
            if (s.equals("Back")){
                new RMPWindow();
                window.dispose();
            } else if (s.equals("Produce")) {
                try {
                    int amount = NumberInput.parseInt(window.amp.getText());
                    double cost = amount * producer.cost;
                    if (amount <= 0) {
                        JOptionPane.showMessageDialog(window, "Amount must be positive.");
                        return;
                    }
                    if (producer.fund < cost){
                        JOptionPane.showMessageDialog(window,"Not Enough Fund");
                        return;
                    }
                    if ((long) producer.stock + amount > producer.capacity) {
                        JOptionPane.showMessageDialog(window,"Not Enough Capacity");
                        return;
                    }
                    producer.stock += amount;
                    producer.fund -= cost;
                    window.fund.setText(String.valueOf(producer.fund));
                    window.stock.setText(String.valueOf(producer.stock));
                    JOptionPane.showMessageDialog(window,"Production Successful!");
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(window, "Please enter a valid number.");
                }
            }
        }
    }
}

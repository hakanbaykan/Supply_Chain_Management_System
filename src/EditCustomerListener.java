import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditCustomerListener implements ActionListener {
    EditCustomerWindow window;
    EditCustomerListener(EditCustomerWindow wimdow){
        this.window = wimdow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            if (button.getText().equals("Shop")){
                ShoppingWindow window1 = new ShoppingWindow(window);
                window.dispose();
            } else if (button.getText().equals("View Inventory")) {
                CustomerInventory inventory = new CustomerInventory(window);
                window.dispose();
            }
        }
    }
}

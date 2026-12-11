import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddCustomerAction implements ActionListener {
    CustomerWindow parent;
    AddCustomerWindow window;

    AddCustomerAction(CustomerWindow parent, AddCustomerWindow window){
        this.parent = parent;
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = window.name.getText().trim();
        if (s.isEmpty()){
            JOptionPane.showMessageDialog(window,"Please Enter a Name");
            return;
        }
        try {
            double initial = NumberInput.parseDouble(window.balance.getText());
            if (initial < 0){
                JOptionPane.showMessageDialog(window,"Balance can not be Negative");
                return;
            }
            Customer customer = new Customer(s, initial);
            parent.customerListModel.addElement(customer);
            DataStore.customers.add(customer);
            window.dispose();
        } catch (NumberFormatException a){
            JOptionPane.showMessageDialog(window,"Enter a valid number for Balance");
        }
    }
}

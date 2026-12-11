import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerListener implements ActionListener {
    CustomerWindow cus;

    CustomerListener(CustomerWindow cus){
        this.cus = cus;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("Add New Customer")){
                new AddCustomerWindow(cus);
            } else if (s.equals("Edit Customer")) {
                if (cus.customerList.isSelectionEmpty()){
                    JOptionPane.showMessageDialog(cus,"Please Select a Customer");
                    return;
                }
                new EditCustomerWindow(cus);
                cus.dispose();
            } else if (s.equals("Delete Customer")) {
                Customer customer = cus.customerList.getSelectedValue();
                if (customer == null){
                    JOptionPane.showMessageDialog(cus,"Please Select a Customer");
                    return;
                }
                cus.customerListModel.removeElement(customer);
                DataStore.customers.remove(customer);
            }
        }
    }
}

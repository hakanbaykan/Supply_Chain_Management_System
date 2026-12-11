import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProducerAction implements ActionListener {
    AddProducerWindow form;
    RMPWindow parent;

    public ProducerAction(AddProducerWindow form, RMPWindow parent) {
        this.form = form;
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("OK")){
                String name = form.name.getText().trim();
                if (name.isEmpty()){
                    JOptionPane.showMessageDialog(form,"Please Type a Name");
                    return;
                }
                try {
                    double cost = NumberInput.parseDouble(form.cost.getText());
                    double price = NumberInput.parseDouble(form.sellingPrice.getText());
                    int capacity = NumberInput.parseInt(form.capacity.getText());
                    double fund = NumberInput.parseDouble(form.initialfund.getText());
                    if (cost <= 0 || price <= 0 || capacity <= 0 || fund <= 0){
                        JOptionPane.showMessageDialog(form,"Can not be 0 or Negative");
                        return;
                    }
                    Producer newProducer = new Producer(name, fund, price, capacity, 0, cost);
                    DataStore.producers.add(newProducer);
                    parent.getModel().addElement(newProducer);
                    form.dispose();
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(form,
                            "Cost, Price, Capacity, and Fund must all be valid numbers.\nPlease correct your input.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else if (s.equals("Cancel")) {
                form.dispose();
            }
        }
    }
}

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditFactoryListener implements ActionListener {
    EditFactoryWindow window;

    public EditFactoryListener(EditFactoryWindow window){
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            Factory factory = window.factory;
            if (s.equals("Back")){
                window.dispose();
                new FactoryWindow();
            } else if (s.equals("Buy")) {
                Producer producer = (Producer) window.rawbox.getSelectedItem();
                if (producer == null){
                    JOptionPane.showMessageDialog(window,"No Raw Material to Buy. A Producer must Produce First");
                    return;
                }
                try {
                    int amount = NumberInput.parseInt(window.amount.getText());
                    double total = amount * producer.sellingPrice;
                    if (amount <= 0){
                        JOptionPane.showMessageDialog(window,"Amount must be Positive Number");
                        return;
                    } else if (total > factory.balance) {
                        JOptionPane.showMessageDialog(window,"Balance is not enough");
                        return;
                    } else if (producer.stock < amount) {
                        JOptionPane.showMessageDialog(window,"Not Enough Stock");
                        return;
                    } else if ((long) factory.getTotalRawStock() + amount > factory.capacity) {
                        JOptionPane.showMessageDialog(window,"Not enough Capacity");
                        return;
                    }
                    factory.balance -= total;
                    producer.fund += total;
                    producer.stock -= amount;
                    factory.addRawMaterial(producer, amount);
                    window.stock.setText(String.valueOf(producer.stock));
                    window.balance.setText(String.valueOf(factory.balance));
                    JOptionPane.showMessageDialog(window,"Purchase Successful!");
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(window,"Enter a Valid Number");
                }
            } else if (s.equals("Create Design")) {
                if (factory.getTotalRawStock() <= 0){
                    JOptionPane.showMessageDialog(window,"Buy a Raw Material First");
                    return;
                }
                new CreateDesign(window);
                window.dispose();
            } else if (s.equals("Produce Product")) {
                if (factory.designs.isEmpty()){
                    JOptionPane.showMessageDialog(window,"Create Design!");
                    return;
                }
                new ProduceProduct(window);
                window.dispose();
            } else if (s.equals("View Inventory")) {
                new Inventory(window);
                window.dispose();
            } else if (s.equals("Destroy Byproduct")) {
                if (factory.byproducts.isEmpty()){
                    JOptionPane.showMessageDialog(window,"There are no Byproducts to Destroy");
                    return;
                }
                new DestroyByproduct(window);
                window.dispose();
            }
        }
    }
}

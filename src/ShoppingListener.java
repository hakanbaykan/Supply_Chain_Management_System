import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShoppingListener implements ActionListener {
    ShoppingWindow window;

    ShoppingListener(ShoppingWindow window){
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Market market = (Market) window.marketbox.getSelectedItem();
        Product item = (Product) window.productbox.getSelectedItem();
        Customer customer = window.window.customer;
        if (market == null || item == null){
            JOptionPane.showMessageDialog(window,"No Product Available in Markets");
            return;
        }
        try {
            int amount = NumberInput.parseInt(window.amount.getText());
            double cost = amount * item.price;
            if (amount <= 0){
                JOptionPane.showMessageDialog(window,"Amount must be Positive");
                return;
            }
            if (amount > item.amount){
                JOptionPane.showMessageDialog(window,"Not Enough Stock");
                return;
            }
            if (cost > customer.balance){
                JOptionPane.showMessageDialog(window,"Not Enough Balance");
                return;
            }
            item.amount -= amount;
            market.balance += cost;
            customer.balance -= cost;

            Product owned = customer.findItem(item);
            if (owned == null){
                customer.products.add(new Product(item.name, amount, item.price, item.factory));
            } else {
                owned.amount += amount;
            }
            window.refreshLabels();
            JOptionPane.showMessageDialog(window,"Purchase Successful!");
        } catch (NumberFormatException a){
            JOptionPane.showMessageDialog(window,"Enter a Valid Number");
        }
    }
}

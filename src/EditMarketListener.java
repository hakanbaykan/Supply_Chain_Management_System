import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditMarketListener implements ActionListener {
    EditMarketWindow window;

    public EditMarketListener(EditMarketWindow window){
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            Market market = window.market;
            if (button.getText().equals("Buy")){
                Product product = (Product) window.productbox.getSelectedItem();
                if (product == null){
                    JOptionPane.showMessageDialog(window,"No Product Available from Factories");
                    return;
                }
                try {
                    int amount = NumberInput.parseInt(window.amount.getText());
                    double cost = amount * product.price;
                    if (amount <= 0){
                        JOptionPane.showMessageDialog(window,"Amount must be Positive");
                        return;
                    }
                    if (amount > product.amount){
                        JOptionPane.showMessageDialog(window,"Not Enough Stock");
                        return;
                    }
                    if (cost > market.balance) {
                        JOptionPane.showMessageDialog(window,"Not Enough Balance");
                        return;
                    }
                    product.amount -= amount;
                    product.factory.balance += cost;
                    market.balance -= cost;

                    Product item = market.findItem(product);
                    if (item == null){
                        // A new item starts at the price the market paid; change it with Update Price.
                        item = new Product(product.name, amount, product.price, product.factory);
                        market.stock.add(item);
                        window.stockbox.addItem(item);
                    } else {
                        item.amount += amount;
                    }
                    window.stockbox.setSelectedItem(item);
                    window.refreshLabels();
                    JOptionPane.showMessageDialog(window,"Purchase Successful!");
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(window,"Enter a Valid Number");
                }
            } else if (button.getText().equals("Update Price")) {
                Product item = (Product) window.stockbox.getSelectedItem();
                if (item == null){
                    JOptionPane.showMessageDialog(window,"Buy a Product First");
                    return;
                }
                try {
                    double price = NumberInput.parseDouble(window.price.getText());
                    if (price <= 0){
                        JOptionPane.showMessageDialog(window,"Price must be Positive");
                        return;
                    }
                    item.price = price;
                    window.refreshLabels();
                    JOptionPane.showMessageDialog(window,"Price Updated!");
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(window,"Enter a Valid Number");
                }
            }
        }
    }
}

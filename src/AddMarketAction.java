import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddMarketAction implements ActionListener {
    AddMarketWindow window;
    MarketWindow parent;

    AddMarketAction(AddMarketWindow window, MarketWindow parent){
        this.window = window;
        this.parent = parent;
    }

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
            Market market = new Market(s, initial);
            parent.marketListModel.addElement(market);
            DataStore.markets.add(market);
            window.dispose();
        } catch (NumberFormatException a){
            JOptionPane.showMessageDialog(window,"Enter a valid number for Balance");
        }
    }
}

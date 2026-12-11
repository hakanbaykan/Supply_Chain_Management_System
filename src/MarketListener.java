import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MarketListener implements ActionListener {
    MarketWindow mar;

    public MarketListener(MarketWindow mar){
        this.mar = mar;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            if (button.getText().equals("Add New Market")){
                new AddMarketWindow(mar);
            } else if (button.getText().equals("Edit Market")) {
                if (mar.marketList.isSelectionEmpty()){
                    JOptionPane.showMessageDialog(mar,"Please Select a Market");
                    return;
                }
                new EditMarketWindow(mar);
                mar.dispose();
            }
        }
    }
}

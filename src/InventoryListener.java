import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InventoryListener implements ActionListener {
    Inventory inventory;

    public InventoryListener(Inventory inventory){
        this.inventory = inventory;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            if (button.getText().equals("Back")){
                new EditFactoryWindow(inventory.window.window);
                inventory.dispose();
            }
        }
    }
}

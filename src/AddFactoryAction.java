import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddFactoryAction implements ActionListener {

    AddFactoryWindow window;
    FactoryWindow parent;

    public AddFactoryAction(AddFactoryWindow window, FactoryWindow parent){
        this.window = window;
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("Cancel")){
                window.dispose();
            } else if (s.equals("OK")) {
                String name = window.FactoryName.getText().trim();
                if (name.isEmpty()){
                    JOptionPane.showMessageDialog(window,"Please Type a Name");
                    return;
                }
                try {
                    double balance = NumberInput.parseDouble(window.InitialBalance.getText());
                    int capacity = NumberInput.parseInt(window.Capacity.getText());
                    if (balance <= 0 || capacity <= 0){
                        JOptionPane.showMessageDialog(window,"Can Not Be 0 or Negative");
                        return;
                    }
                    Factory factory = new Factory(name, balance, capacity);
                    parent.factoryListModel.addElement(factory);
                    DataStore.factories.add(factory);
                    window.dispose();
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(window,"Capacity and Initial Balance must be Valid Numbers");
                }
            }
        }
    }
}

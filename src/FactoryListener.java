import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FactoryListener implements ActionListener {
    FactoryWindow fac;

    public FactoryListener(FactoryWindow fac){
        this.fac = fac;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("Back")){
                fac.dispose();
                new BaseWindow();
            } else if (s.equals("Add New Factory")) {
                new AddFactoryWindow(fac);
            } else if (s.equals("Edit Factory")) {
                if (fac.factoryList.isSelectionEmpty()){
                    JOptionPane.showMessageDialog(fac,"Please Choose a Factory");
                    return;
                }
                new EditFactoryWindow(fac);
                fac.dispose();
            }
        }
    }
}

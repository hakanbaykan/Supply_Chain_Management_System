import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.ActionEvent;


public class RMPActionListener implements ActionListener {
    RMPWindow rmp;

    public RMPActionListener(RMPWindow rmp) {
        this.rmp = rmp;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button) {
            String text = button.getText();

            if (text.equals("Add New Producer")) {
                new AddProducerWindow(rmp);
            } else if (text.equals("Back")) {
                new BaseWindow();
                rmp.dispose();
            } else if (text.equals("Edit Producer")) {
                if (rmp.producerList.isSelectionEmpty()){
                    JOptionPane.showMessageDialog(rmp,"Please Select a Producer");
                }else {
                EditProducerWindow editProducerWindow = new EditProducerWindow(rmp);
            rmp.dispose();}
            }
        }
    }
}
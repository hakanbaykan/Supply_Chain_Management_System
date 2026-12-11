import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RawMaterialSelector implements ActionListener {
    private final EditFactoryWindow window;

    public RawMaterialSelector(EditFactoryWindow window) {
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Producer selected = (Producer) window.rawbox.getSelectedItem();
        if (selected != null) {
            window.stock.setText(String.valueOf(selected.stock));
        }
    }
}
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RawboxDesign implements ActionListener {
    private final CreateDesign design;

    public RawboxDesign(CreateDesign design) {
        this.design = design;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Producer selected = (Producer) design.rawbox.getSelectedItem();
        if (selected != null){
            design.stock.setText(String.valueOf(design.window.factory.getRawStock(selected)));
        }
    }
}

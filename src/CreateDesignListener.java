import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateDesignListener implements ActionListener {
    CreateDesign design;

    public CreateDesignListener(CreateDesign design){
        this.design = design;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("Back")){
                new EditFactoryWindow(design.window.window);
                design.dispose();
            } else if (s.equals("Add Input")) {
                Producer producer = (Producer) design.rawbox.getSelectedItem();
                if (producer == null){
                    JOptionPane.showMessageDialog(design,"Please Select a Raw Material");
                    return;
                }
                String string = design.inputam.getText().trim();
                if (string.isEmpty()){
                    JOptionPane.showMessageDialog(design,"Please Enter a input");
                    return;
                }
                try {
                    int amount = NumberInput.parseInt(string);
                    if (amount <= 0){
                        JOptionPane.showMessageDialog(design,"Input Can not be 0 or Negative");
                        return;
                    }
                    design.inputProducer = producer;
                    design.inputAmount = amount;
                    design.addin.setText(producer.name + ":" + amount);
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(design,"Enter a Valid Number");
                }
            } else if (s.equals("Save Design")) {
                Factory factory = design.window.factory;
                String name = design.name.getText().trim();
                String byname = design.bynaem.getText().trim();
                if (name.isEmpty() || byname.isEmpty()){
                    JOptionPane.showMessageDialog(design,"Please Enter Product and Byproduct Names");
                    return;
                }
                if (factory.findDesign(name) != null){
                    JOptionPane.showMessageDialog(design,"A Design with this Name Already Exists");
                    return;
                }
                if (design.inputProducer == null){
                    JOptionPane.showMessageDialog(design,"Please Add an Input First");
                    return;
                }
                try {
                    double cost = NumberInput.parseDouble(design.cost.getText());
                    double bycost = NumberInput.parseDouble(design.bycost.getText());
                    int byamount = NumberInput.parseInt(design.byamount.getText());
                    if (cost <= 0 || bycost <= 0 || byamount <= 0){
                        JOptionPane.showMessageDialog(design,"Can not be 0 or Negative");
                        return;
                    }
                    factory.designs.add(new Design(name, byname, cost, bycost, byamount, design.inputProducer, design.inputAmount));
                    JOptionPane.showMessageDialog(design,"Design saved Successfully!");
                    new EditFactoryWindow(design.window.window);
                    design.dispose();
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(design,"Enter a Valid Number");
                }
            }
        }
    }
}

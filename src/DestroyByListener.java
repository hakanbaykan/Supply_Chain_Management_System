import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DestroyByListener implements ActionListener {
    DestroyByproduct destroyByproduct;

    public DestroyByListener(DestroyByproduct destroyByproduct){
        this.destroyByproduct = destroyByproduct;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("Back")){
                new EditFactoryWindow(destroyByproduct.window.window);
                destroyByproduct.dispose();
            } else if (s.equals("Destroy")) {
                Byproduct byproduct = (Byproduct) destroyByproduct.bybox.getSelectedItem();
                Factory factory = destroyByproduct.window.factory;
                if (byproduct == null){
                    JOptionPane.showMessageDialog(destroyByproduct,"There are no Byproducts to Destroy");
                    return;
                }
                try {
                    int amount = NumberInput.parseInt(destroyByproduct.amount.getText());
                    double cost = amount * byproduct.cost;
                    if (amount <= 0){
                        JOptionPane.showMessageDialog(destroyByproduct,"Amount must be Positive");
                        return;
                    }
                    if (amount > byproduct.amount){
                        JOptionPane.showMessageDialog(destroyByproduct,"Amount can't be larger than amount of Byproduct");
                        return;
                    }
                    if (cost > factory.balance) {
                        JOptionPane.showMessageDialog(destroyByproduct,"Not Enough Fund");
                        return;
                    }
                    byproduct.amount -= amount;
                    factory.balance -= cost;
                    if (byproduct.amount == 0){
                        factory.byproducts.remove(byproduct);
                        destroyByproduct.bybox.removeItem(byproduct);
                    }
                    destroyByproduct.updateStock();
                    JOptionPane.showMessageDialog(destroyByproduct,"Destroyed Successfully!");
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(destroyByproduct,"Enter a Valid Number");
                }
            }
        }
    }
}

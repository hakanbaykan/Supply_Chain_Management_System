import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProduceProductListener implements ActionListener {
    ProduceProduct produceProduct;

    public ProduceProductListener(ProduceProduct produceProduct){
        this.produceProduct = produceProduct;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton button){
            String s = button.getText();
            if (s.equals("Back")){
                produceProduct.dispose();
                new EditFactoryWindow(produceProduct.window.window);
            } else if (s.equals("Produce")) {
                Design design = (Design) produceProduct.designbox.getSelectedItem();
                Factory factory = produceProduct.window.factory;
                if (design == null){
                    JOptionPane.showMessageDialog(produceProduct,"Please Select a Design");
                    return;
                }
                try {
                    int amount = NumberInput.parseInt(produceProduct.amount.getText());
                    if (amount <= 0){
                        JOptionPane.showMessageDialog(produceProduct,"Can Not be Negative or 0");
                        return;
                    }
                    long required = (long) amount * design.inamount;
                    if (required > factory.getRawStock(design.producer)) {
                        JOptionPane.showMessageDialog(produceProduct,"Not Enough Stock");
                        return;
                    }
                    factory.removeRawMaterial(design.producer, (int) required);

                    Product product = factory.findProduct(design.name);
                    if (product == null){
                        factory.products.add(new Product(design.name, amount, design.cost, factory));
                    } else {
                        product.amount += amount;
                    }

                    Byproduct byproduct = factory.findByproduct(design.byname);
                    if (byproduct == null){
                        factory.byproducts.add(new Byproduct(design.byname, design.byamount * amount, design.bycost));
                    } else {
                        byproduct.amount += design.byamount * amount;
                    }
                    JOptionPane.showMessageDialog(produceProduct,"Produced Successfully!");
                } catch (NumberFormatException a){
                    JOptionPane.showMessageDialog(produceProduct,"Enter a Valid Number");
                }
            }
        }
    }
}

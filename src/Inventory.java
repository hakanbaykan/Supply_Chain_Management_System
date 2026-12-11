import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class Inventory extends JFrame {
    EditFactoryWindow window;
    JButton back;

    public Inventory(EditFactoryWindow window){
        this.window = window;
        Factory factory = window.factory;
        setTitle("Inventory-Factory:" + factory.name);
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        topPanel.add(back);
        add(topPanel, BorderLayout.NORTH);

        JTextArea rawarea = createArea();
        for (Map.Entry<Producer, Integer> entry : factory.rawMaterials.entrySet()){
            rawarea.append(entry.getKey().name + ": " + entry.getValue() + "\n");
        }

        JTextArea productarea = createArea();
        for (Product product : factory.products){
            productarea.append(product.name + ": " + product.amount + "\n");
        }

        JTextArea byproductarea = createArea();
        for (Byproduct byproduct : factory.byproducts){
            byproductarea.append(byproduct.name + ": " + byproduct.amount + "\n");
        }

        JPanel mainPanel = new JPanel(new GridLayout(3,1));
        mainPanel.add(titled("Raw Materials:", rawarea));
        mainPanel.add(titled("Products:", productarea));
        mainPanel.add(titled("Byproducts:", byproductarea));
        add(mainPanel, BorderLayout.CENTER);

        back.addActionListener(new InventoryListener(this));
        setVisible(true);
    }

    private JTextArea createArea(){
        JTextArea area = new JTextArea();
        area.setEditable(false);
        return area;
    }

    private JPanel titled(String title, JTextArea area){
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        return panel;
    }
}

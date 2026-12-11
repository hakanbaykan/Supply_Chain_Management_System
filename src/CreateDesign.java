import javax.swing.*;
import java.awt.*;

public class CreateDesign extends JFrame {
    JComboBox<Producer> rawbox;
    EditFactoryWindow window;
    JButton save, input, back;
    JLabel stock;
    JTextArea addin;
    JTextField name, cost, bynaem, byamount, bycost, inputam;
    Producer inputProducer;
    int inputAmount;

    public CreateDesign(EditFactoryWindow window){
        this.window = window;
        Factory factory = window.factory;
        setTitle("Create Design");
        JPanel mainpanel = new JPanel(new GridLayout(9,2,10,10));
        mainpanel.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));
        add(mainpanel,BorderLayout.CENTER);
        setSize(420,460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        add(topPanel,BorderLayout.NORTH);
        back = new JButton("Back");
        topPanel.add(back);

        name = new JTextField();
        mainpanel.add(new JLabel("Product Name:"));
        mainpanel.add(name);

        cost = new JTextField();
        mainpanel.add(new JLabel("Product Cost:"));
        mainpanel.add(cost);

        bynaem = new JTextField();
        mainpanel.add(new JLabel("Byproduct Name:"));
        mainpanel.add(bynaem);

        byamount = new JTextField();
        mainpanel.add(new JLabel("Byproduct Amount:"));
        mainpanel.add(byamount);

        bycost = new JTextField();
        mainpanel.add(new JLabel("Byproduct Cost:"));
        mainpanel.add(bycost);

        rawbox = new JComboBox<>();
        for (Producer producer : factory.rawMaterials.keySet()){
            if (factory.getRawStock(producer) > 0){
                rawbox.addItem(producer);
            }
        }
        mainpanel.add(new JLabel("Input (Raw Material):"));
        mainpanel.add(rawbox);

        stock = new JLabel();
        mainpanel.add(new JLabel("Selected Stock:"));
        Producer selected = (Producer) rawbox.getSelectedItem();
        if (selected != null){
            stock.setText(String.valueOf(factory.getRawStock(selected)));
        }
        mainpanel.add(stock);

        inputam = new JTextField();
        mainpanel.add(new JLabel("Input Amount (per unit):"));
        mainpanel.add(inputam);

        input = new JButton("Add Input");
        addin = new JTextArea();
        addin.setEditable(false);
        mainpanel.add(input);
        mainpanel.add(addin);

        save = new JButton("Save Design");
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        add(bottomPanel,BorderLayout.SOUTH);
        bottomPanel.add(save);

        CreateDesignListener listener = new CreateDesignListener(this);
        back.addActionListener(listener);
        input.addActionListener(listener);
        save.addActionListener(listener);
        rawbox.addActionListener(new RawboxDesign(this));

        setVisible(true);
    }
}

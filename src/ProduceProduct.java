import javax.swing.*;
import java.awt.*;

public class ProduceProduct extends JFrame {
    JComboBox<Design> designbox;
    JTextField amount;
    JLabel input;
    JButton Produce, back;
    EditFactoryWindow window;

    public ProduceProduct(EditFactoryWindow window){
        this.window = window;
        setSize(400,400);
        setTitle("Product Manufacturing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JPanel mainpanel = new JPanel(new GridLayout(3,2,10,10));
        mainpanel.setBorder(BorderFactory.createEmptyBorder(30,40,20,40));
        add(mainpanel,BorderLayout.CENTER);
        add(topPanel,BorderLayout.NORTH);

        back = new JButton("Back");
        topPanel.add(back);

        mainpanel.add(new JLabel("Select Design"));
        designbox = new JComboBox<>();
        for (Design design : window.factory.designs){
            designbox.addItem(design);
        }
        mainpanel.add(designbox);

        mainpanel.add(new JLabel("Input per Unit:"));
        input = new JLabel();
        mainpanel.add(input);

        mainpanel.add(new JLabel("Amount to Produce"));
        amount = new JTextField();
        amount.setPreferredSize(new Dimension(150,25));
        JPanel amountPanel = new JPanel(new GridBagLayout());
        amountPanel.add(amount);
        mainpanel.add(amountPanel);

        JPanel bottompanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        Produce = new JButton("Produce");
        Produce.setPreferredSize(new Dimension(150,25));
        bottompanel.add(Produce);
        add(bottompanel,BorderLayout.SOUTH);

        designbox.addActionListener(e -> updateInput());
        updateInput();

        ProduceProductListener listener = new ProduceProductListener(this);
        back.addActionListener(listener);
        Produce.addActionListener(listener);

        setVisible(true);
    }

    void updateInput(){
        Design design = (Design) designbox.getSelectedItem();
        input.setText(design == null ? "-" : design.inamount + " x " + design.producer.name);
    }
}

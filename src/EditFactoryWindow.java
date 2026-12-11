import javax.swing.*;
import java.awt.*;

public class EditFactoryWindow extends JFrame {
    JButton buy,create,destroy,produce,view,back;
    JTextField amount;
    FactoryWindow window;
    Factory factory;
    JComboBox<Producer> rawbox;
    JLabel stock,balance;


    public EditFactoryWindow(FactoryWindow window){
        this.window = window;
        factory = window.factoryList.getSelectedValue();
        setTitle("Factory:"+factory.name);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);

        JPanel topPanel = new JPanel(new GridLayout(6,2,10,10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10,40,10,20));
        add(topPanel,BorderLayout.CENTER);


        topPanel.add(new JLabel("Name:"));
        JLabel name = new JLabel(factory.name);
        topPanel.add(name);

        topPanel.add(new JLabel("Balance:"));
         balance = new JLabel(String.valueOf(factory.balance));
        topPanel.add(balance);

        topPanel.add(new JLabel("Capacity:"));
        JLabel capacity = new JLabel(String.valueOf(factory.capacity));
        topPanel.add(capacity);

        topPanel.add(new JLabel("Select Raw Material:"));
         rawbox = new JComboBox<>();
        for (Producer producer : DataStore.producers){
            if (producer.stock>0){
            rawbox.addItem(producer);}
        } topPanel.add(rawbox);

        topPanel.add(new JLabel("Selected Stock:"));
         stock = new JLabel();
        Producer selectedProducer = (Producer) rawbox.getSelectedItem();
        if (selectedProducer != null){
            stock.setText(String.valueOf(selectedProducer.stock));
        } topPanel.add(stock);

        topPanel.add(new JLabel("Amount:"));
        amount = new JTextField();
        topPanel.add(amount);

       JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
       add(backPanel,BorderLayout.NORTH);
       back = new JButton("Back");
       backPanel.add(back);

       JPanel lowPanel = new JPanel(new GridLayout(5,1,5,5));
       add(lowPanel,BorderLayout.SOUTH);
       buy = new JButton("Buy");
       create = new JButton("Create Design");
       produce = new JButton("Produce Product");
       destroy = new JButton("Destroy Byproduct");
       view = new JButton("View Inventory");
       lowPanel.add(buy);
       lowPanel.add(create);
       lowPanel.add(produce);
       lowPanel.add(destroy);
       lowPanel.add(view);

    RawMaterialSelector selector = new RawMaterialSelector(this);
    rawbox.addActionListener(selector);


       EditFactoryListener listener = new EditFactoryListener(this);
       back.addActionListener(listener);
       buy.addActionListener(listener);
       create.addActionListener(listener);
       produce.addActionListener(listener);
       destroy.addActionListener(listener);
       view.addActionListener(listener);







        setVisible(true);




    }

}

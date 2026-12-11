import javax.swing.*;
import java.awt.*;

public class EditProducerWindow extends JFrame {
    JButton back, Produce;
    Producer producer;
    RMPWindow rmp;
    JTextField amp;
    JLabel fund;
    JLabel stock;
    public EditProducerWindow(RMPWindow rmp){
        this.rmp = rmp;
        producer = rmp.producerList.getSelectedValue();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);
        setTitle("Producer: "+producer.name);
        setLayout(new BorderLayout());
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        topPanel.add(back);
        add(topPanel,BorderLayout.NORTH);
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5,2,10,10));
        add(mainPanel,BorderLayout.CENTER);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 10, 50));

        JLabel name = new JLabel(rmp.producerList.getSelectedValue().name);
       mainPanel.add(new JLabel("Name:"));
        mainPanel.add(name);

         fund = new JLabel(String.valueOf(rmp.producerList.getSelectedValue().fund));
        mainPanel.add(new JLabel("Fund:"));
        mainPanel.add(fund);

         stock = new JLabel(String.valueOf(rmp.producerList.getSelectedValue().stock));
        mainPanel.add(new JLabel("Stock:"));
        mainPanel.add(stock);

        JLabel capacity = new JLabel(String.valueOf(rmp.producerList.getSelectedValue().capacity));
        mainPanel.add(new JLabel("Capacity:"));
        mainPanel.add(capacity);

         amp = new JTextField();
        amp.setSize(200,50);
        mainPanel.add(new JLabel("Amount to Produce:"));
        mainPanel.add(amp);

        Produce = new JButton("Produce");
        Produce.setPreferredSize(new Dimension(200,50));
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        bottomPanel.add(Produce);
        add(bottomPanel, BorderLayout.SOUTH);

    EditProducerListener listener = new EditProducerListener(this);
    back.addActionListener(listener);
    Produce.addActionListener(listener);





        setVisible(true);


    }
}

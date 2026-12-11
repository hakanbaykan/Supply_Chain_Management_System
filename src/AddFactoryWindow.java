import javax.swing.*;
import java.awt.*;

public class AddFactoryWindow extends JFrame {
    JTextField FactoryName,InitialBalance,Capacity;
    JButton OK,Cancel;
    public AddFactoryWindow(FactoryWindow window){
        setTitle("Add New Factory");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(200,200);
        JPanel lowPanel = new JPanel();
        lowPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        add(lowPanel,BorderLayout.SOUTH);

        OK = new JButton("OK");
        Cancel = new JButton("Cancel");
        lowPanel.add(Cancel);
        lowPanel.add(OK);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3,2,5,5));
        add(mainPanel,BorderLayout.CENTER);

        FactoryName = new JTextField();
        mainPanel.add(new JLabel("Factory Name:"));
        mainPanel.add(FactoryName);

        InitialBalance = new JTextField();
        mainPanel.add(new JLabel("Initial Balance:"));
        mainPanel.add(InitialBalance);

        Capacity = new JTextField();
        mainPanel.add(new JLabel("Capacity"));
        mainPanel.add(Capacity);

        AddFactoryAction listener = new AddFactoryAction(this,window);
    OK.addActionListener(listener);
    Cancel.addActionListener(listener);



        setVisible(true);

    }




}

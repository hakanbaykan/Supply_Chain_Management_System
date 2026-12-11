import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddMarketWindow extends JFrame {
    JTextField name,balance;
    JButton ok,cancel;

    public AddMarketWindow(MarketWindow window){
        setTitle("Add New Market");
        setSize(200,200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel lowPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        add(lowPanel,BorderLayout.SOUTH);
        cancel = new JButton("Cancel");
        ok = new JButton("OK");
        lowPanel.add(cancel);
        lowPanel.add(ok);

        JPanel mainPanel = new JPanel(new GridLayout(2,2,5,10));
        name = new JTextField();
        mainPanel.add(new JLabel("Market Name:"));
        mainPanel.add(name);

        mainPanel.add(new JLabel("Initial Balance:"));
        balance = new JTextField();
        mainPanel.add(balance);
        add(mainPanel,BorderLayout.CENTER);

    cancel.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();
        }
    });
AddMarketAction listener = new AddMarketAction(this,window);
ok.addActionListener(listener);



     setVisible(true);





    }









}

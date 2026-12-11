import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyActionListener  implements ActionListener {
    JFrame baseWindow;
    RMPWindow rmp;
    FactoryWindow fac;
    MarketWindow mar;
    CustomerWindow cus;
    MyActionListener(JFrame window){
        this.baseWindow = window;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
       if (e.getSource() instanceof JButton button){
           String s = button.getText();
           if (s.equals("Exit")){
               System.exit(0);
           } else if (s.equals("Raw Material Producers")) {
                rmp = new RMPWindow();
               baseWindow.dispose();
           } else if (s.equals("Factories")) {
               fac = new FactoryWindow();
               baseWindow.dispose();
           } else if (s.equals("Markets")) {
               mar = new MarketWindow();
               baseWindow.dispose();
           } else if (s.equals("Customers")) {
               cus = new CustomerWindow();
               baseWindow.dispose();
           }


       }
            
        }


    }


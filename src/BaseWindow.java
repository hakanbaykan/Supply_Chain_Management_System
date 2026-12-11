import javax.swing.*;
import java.awt.*;

public class BaseWindow extends JFrame {
    JButton RMPbutton, FacButton, MarkButton, CusButton, exitButton;
    public BaseWindow(){
        setTitle("Supply Chain Management System");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       JPanel buttonPanel = new JPanel();
       buttonPanel.setLayout(new GridLayout(4,1,10,10));

        JPanel topPanel = new JPanel(new BorderLayout());
         exitButton = new JButton("Exit");
        exitButton.setMargin(new Insets(2,8,2,8));
         RMPbutton = new JButton("Raw Material Producers");
         FacButton = new JButton("Factories");
         MarkButton = new JButton("Markets");
         CusButton = new JButton("Customers");
        topPanel.add(exitButton,BorderLayout.EAST);
        buttonPanel.add(RMPbutton);
        buttonPanel.add(FacButton);
        buttonPanel.add(MarkButton);
        buttonPanel.add(CusButton);
        add(topPanel,BorderLayout.NORTH);
        add(buttonPanel);
        MyActionListener listener = new MyActionListener(this);
        exitButton.addActionListener(listener);
        RMPbutton.addActionListener(listener);
        FacButton.addActionListener(listener);
        MarkButton.addActionListener(listener);
        CusButton.addActionListener(listener);
        setVisible(true);
    }





}

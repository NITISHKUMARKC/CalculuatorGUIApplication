package calculuatorguiaapplication;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
/**
 *
 * @author Nitish Kumar KC
 */
public  class CalculuatorGUIAapplication extends JFrame implements ActionListener{
            JLabel  num1_lbl, num2_lbl,add_lbl,sub_lbl;
            JTextField num1_txt, num2_txt, add_txt,sub_txt;
            JButton add_btn, sub_btn;
            CalculuatorGUIAapplication() {
                    setTitle("Calculator:");
                    setSize(900, 900);
                    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


                    // First number
                    num1_lbl = new JLabel("Enter the First Number:");
                    num1_lbl.setBounds(20, 10, 200, 30);
                    add(num1_lbl);

                    num1_txt = new JTextField();
                    num1_txt.setBounds(20, 50, 200, 30);
                    add(num1_txt);

                    // Second number
                    num2_lbl = new JLabel("Enter the Second Number:");
                    num2_lbl.setBounds(20, 110, 200, 30);
                    add(num2_lbl);

                    num2_txt = new JTextField();
                    num2_txt.setBounds(20, 160, 200, 30);
                    add(num2_txt);

                    // Addition
                    add_lbl = new JLabel("SUM [+]:");
                    add_lbl.setBounds(20, 210, 200, 30);
                    add(add_lbl);

                    add_txt = new JTextField();
                    add_txt.setBounds(20, 260, 200, 30);
                    add(add_txt);

                    // Subtraction
                    sub_lbl = new JLabel("Subtract [-]:");
                    sub_lbl.setBounds(20, 310, 200, 30);
                    add(sub_lbl);

                    sub_txt = new JTextField();
                    sub_txt.setBounds(20, 360, 200, 30);
                    add(sub_txt);

                    // Buttons
                    add_btn = new JButton("Addition [+]");
                    add_btn.setBounds(20, 410, 200, 30);
                    add(add_btn);

                    sub_btn = new JButton("Subtract [-]");
                    sub_btn.setBounds(20, 460, 200, 30);
                    add(sub_btn);

                    setLayout(null);
                    setVisible(true);
                    
                   add_btn.addActionListener(this);
                   sub_btn.addActionListener(this);
        
                
            }
             @Override
        public void actionPerformed(ActionEvent ae){
            String n1=num1_txt.getText();
            String n2=num2_txt.getText();
       
            if(ae.getSource()==add_btn){
                int sum=Integer.parseInt(n1)+Integer.parseInt(n2);
                add_txt.setText(String.valueOf(sum));
            }
            else if(ae.getSource()==sub_btn){
                int difference=Integer.parseInt(n1)-Integer.parseInt(n2);
                sub_txt.setText(String.valueOf(difference));
            }
            
        }

   
    public static void main(String[] args) {
        new CalculuatorGUIAapplication();
    }


}

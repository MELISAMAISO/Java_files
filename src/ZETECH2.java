import javax.swing.*;

//Using constructors
public class ZETECH2 {
    {
        JFrame zu = new JFrame("ZETECH UNIVERSITY");//creating instance of JFrame
            JButton university = new JButton("CLICK");//creating instance of JButton
            university.setBounds(130, 100, 100, 40);//x-axis, y-axis, width, height
            zu.add(university);//adding button in JFrame
            zu.setSize(400, 500);//400 width and 500 height
            zu.setLayout(null);//using no layout managers
            zu.setVisible(true);//making the frame visible
        }
        public static void main(String[]args)
        {
            new ZETECH2();
        }
    }


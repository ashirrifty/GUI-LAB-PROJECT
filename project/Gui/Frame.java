package Gui;

import javax.swing.*;//gui
import java.awt.*;//color
import java.awt.event.*;///action, event
import java.io.File;//file handle
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.IOException;



public class Frame extends JFrame implements ActionListener,MouseListener{
    JPanel panel;
	JLabel label1,label2,ipanel,u1label,p1label,ualabel,prlabel,ntlabel;
	ImageIcon i1;
	JTextField t1;
	JButton btn1,btn2;
	JPasswordField p1;
    JRadioButton age1,age2,age3;
	ButtonGroup button;
	 JComboBox c;  
	 
	 JTextArea nt;
    JCheckBox box1, box2, box3;
    Color c1,c2,c3,c4;
    Font f;


    public Frame() {
        super("FoodDoo");
        setBounds(700,260,836,730);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		panel = new JPanel(); //helps to write inside the frame wrok as insider frame
        panel.setLayout(null);
        panel.setBounds(30, 20, 1000, 800);
        c1 = new Color(223, 249, 251);
        panel.setBackground(c1);

		label1 = new JLabel("FoodDoo ");
        label1.setBounds(335, 260, 250, 50);
        f = new Font("Aharoni", Font.BOLD, 50);
        c2 = new Color(223, 249, 251);
        label1.setBackground(c2);
        c3 = new Color(181, 52, 113);
        label1.setForeground(c3);
        label1.setOpaque(true);
        label1.setFont(f);
        panel.add(label1);
		super.add(panel);


		label2 = new JLabel("Complete your Signup page");
        label2.setBounds(325, 325, 280, 20);
        f = new Font("Arial", Font.BOLD, 20);
        c2 = new Color(223, 249, 251);
        label2.setBackground(c2);
        c3 = new Color(45, 52, 54);
        label2.setForeground(c3);
        label2.setOpaque(true);
        label2.setFont(f);
        panel.add(label2);
		//super.add(panel);

		i1 = new ImageIcon("IMG/I6.png");
        ipanel = new JLabel(i1);
        ipanel.setBounds(370, 130, 150, 150);
        ipanel.setBackground(c3);
        panel.add(ipanel);

		i1 = new ImageIcon("IMG/I5.png");
        ipanel = new JLabel(i1);
        ipanel.setBounds(-110, -335, 1000, 1000);
        ipanel.setBackground(c3);
        panel.add(ipanel);

		u1label = new JLabel("UserName : ");
        u1label.setBounds(70, 380, 90, 30);
		f = new Font("Aharoni", Font.BOLD, 14);
		c2 = new Color(223, 249, 251);
        u1label.setBackground(c2);
        //c3 = new Color(181, 52, 113);
        u1label.setForeground(c3);
        u1label.setOpaque(true);
		u1label.setFont(f);
        panel.add(u1label);

		t1 = new JTextField(); // userName
        t1.setBounds(170,384, 120, 25);
        panel.add(t1);

		p1label = new JLabel("Password  : ");
        p1label.setBounds(70, 420, 90, 30);
		f = new Font("Aharoni", Font.BOLD, 14);
		c2 = new Color(223, 249, 251);
        p1label.setBackground(c2);
       // c3 = new Color(181, 52, 113);
        p1label.setForeground(c3);
        p1label.setOpaque(true);
		p1label.setFont(f);
        panel.add(p1label);

		p1 = new JPasswordField(); //password
        p1.setBounds(170, 422, 120, 25);
        p1.setEchoChar('*');
        panel.add(p1);
		
		ualabel = new JLabel("Select Age : ");
        ualabel.setBounds(70, 470, 90, 30);
		f = new Font("Aharoni", Font.BOLD, 14);
		c2 = new Color(223, 249, 251);
        ualabel.setBackground(c2);
        //c3 = new Color(181, 52, 113);
        ualabel.setForeground(c3);
        ualabel.setOpaque(true);
		ualabel.setFont(f);
        panel.add(ualabel);
		
		
		age1 = new JRadioButton("[1-10] years");
        age1.setBounds(160, 470, 100, 30);
        age1.setOpaque(false);
        panel.add(age1);

        age2 = new JRadioButton("[11-20] years");
        age2.setBounds(160, 500, 110, 30);
        age2.setOpaque(false);
        panel.add(age2);
		
		age3 = new JRadioButton(" Above 20 ");
        age3.setBounds(160, 530, 110, 30);
        age3.setOpaque(false);
        panel.add(age3);

        button = new ButtonGroup();
        button.add(age1);
        button.add(age2);
		button.add(age3);
		
		ntlabel = new JLabel("Note ");
        ntlabel.setBounds(642, 480, 150, 20);
		f = new Font("Aharoni", Font.BOLD, 12);
		c2 = new Color(223, 249, 251);
        ntlabel.setBackground(c2);
        //c3 = new Color(181, 52, 113);
        ntlabel.setForeground(c3);
        ntlabel.setOpaque(true);
		ntlabel.setFont(f);
        panel.add(ntlabel);
		
		nt = new JTextArea();
        nt.setBounds(640, 500, 150, 50);
        panel.add(nt); 
		
		prlabel = new JLabel("Preference : ");
        prlabel.setBounds(400, 375, 105, 35);
		f = new Font("Aharoni", Font.BOLD, 14);
		c2 = new Color(223, 249, 251);
        prlabel.setBackground(c2);
        //c3 = new Color(181, 52, 113);
        prlabel.setForeground(c3);
        prlabel.setOpaque(true);
		prlabel.setFont(f);
        panel.add(prlabel);
		
		
		box1 = new JCheckBox("SPICY");
        box1.setBounds(520, 380, 80, 30);
        box1.setOpaque(false);
        panel.add(box1);

        box2 = new JCheckBox("SWEET");
        box2.setBounds(520, 415, 80, 30);
        box2.setOpaque(false);
        panel.add(box2);

        box3 = new JCheckBox("BITTER");
        box3.setBounds(520, 450, 80, 30);
        box3.setOpaque(false);
        panel.add(box3);
		
		String[] topic = {"COUNTRY" ,"Bangladesh", "Nepal", "Spain", "German", "Czech Republic", "USA", "Australia" };
        c = new JComboBox(topic);
        c.setBounds(640, 386, 140, 25);
        panel.add(c);
		
		
		btn2 = new JButton("Sign up");
        btn2.setBounds(350, 600, 160, 50);
		f = new Font("Aharoni", Font.BOLD, 20);
		btn2.setFont(f);
		btn2.setOpaque(true);
        btn2.addActionListener(this);
        btn2.addMouseListener(this);  
        panel.add(btn2);
		
		ntlabel = new JLabel("Country");
        ntlabel.setBounds(640, 430, 150, 35);
		c4 = new Color(236, 240, 241);
        ntlabel.setBackground(c4); //c4(236, 240, 241)
        ntlabel.setOpaque(true);
        ntlabel.addMouseListener(this);  
        panel.add(ntlabel);
	}

    public void mouseClicked(MouseEvent me) {
  
      if (me.getSource() == ntlabel) {
        ntlabel.setText("Country Selected");
    }
}
  
         public void mousePressed(MouseEvent me) {}
      
         public void mouseReleased(MouseEvent me) {}
     

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == btn1) {
            btn1.setBackground(Color.BLUE);
            btn1.setForeground(Color.WHITE);
        }
		else if (me.getSource() == btn2) {
        btn2.setBackground(Color.RED);
        btn2.setForeground(Color.WHITE);
    }

	}

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == btn1) {
            btn1.setBackground(Color.WHITE);
            btn1.setForeground(Color.BLACK);
        }
		else if (me.getSource() == btn2) {
        btn2.setBackground(Color.WHITE);
        btn2.setForeground(Color.BLACK);
		
}} 

  public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == btn2) {
	String username = t1.getText();
	
	String selectedTopic = (String) c.getSelectedItem();

        ntlabel.setText("Selected: " + selectedTopic);
      JOptionPane.showMessageDialog(this, "Signup button clicked!");
	}
       
		
    }
	}
	
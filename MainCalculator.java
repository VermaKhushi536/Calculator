import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainCalculator{
    public static void main(String[] args) {
        new Calculator();
    }
}

class Calculator extends JFrame implements ActionListener{

    double num1=0;
    double num2=0;
    double result=0;
    String cal;


    JLabel label = new JLabel();
    JTextField textField = new JTextField(10);
    JRadioButton onButton = new JRadioButton("ON");
    JRadioButton offButton = new JRadioButton("OFF");
    JButton zeroButton = new JButton("0");
    JButton oneButton = new JButton("1");
    JButton twoButton = new JButton("2");
    JButton threeButton = new JButton("3");
    JButton fourButton = new JButton("4");
    JButton fiveButton = new JButton("5");
    JButton sixButton = new JButton("6");
    JButton sevenButton = new JButton("7");
    JButton eightButton = new JButton("8");
    JButton nineButton = new JButton("9");
    JButton dotButton= new JButton(".");
    JButton equalsButton = new JButton("=");
    JButton plusButton = new JButton("+");
    JButton minusButton = new JButton("-");
    JButton mulButton = new JButton("*");
    JButton divButton= new JButton("/");
    JButton clearButton = new JButton("C");
    JButton delButton = new JButton("DEL");

    public Calculator(){
        components();
        calcGui();
        buttonActionListener();
    }

    public void calcGui(){

        getContentPane().setBackground(Color.BLACK);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        setSize(305,510);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void components(){

        label.setBounds(250,0,50,50);
        label.setFont(new Font("Arial",Font.PLAIN,16));
        label.setForeground(Color.white);
        add(label);

        textField.setFont(new Font("arial",Font.BOLD,20));
        textField.setBounds(10,40,270,50);
        textField.setEditable(false);
        textField.setHorizontalAlignment(SwingConstants.RIGHT);
        add(textField);

        onButton.setBounds(10,100,60,25);
        onButton.setSelected(true);
        onButton.setFont(new Font("Arial",Font.BOLD,14));
        onButton.setBackground(Color.BLACK);
        onButton.setForeground(Color.white);
        onButton.setFocusable(false);
        add(onButton);

        offButton.setBounds(10,130,60,25);
        offButton.setSelected(false);
        offButton.setFont(new Font("Arial",Font.BOLD,14));
        offButton.setBackground(Color.BLACK);
        offButton.setForeground(Color.white);
        offButton.setFocusable(false);
        add(offButton);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(onButton);
        buttonGroup.add(offButton);

        clearButton.setBounds(10,170,60,40);
        clearButton.setFont(new Font("Arial",Font.BOLD,20));
        clearButton.setBackground(Color.red);
        clearButton.setForeground(Color.white);
        clearButton.setFocusable(false);
        add(clearButton);

        delButton.setBounds(80,170,60,40);
        delButton.setFont(new Font("Arial",Font.BOLD,12));
        delButton.setBackground(Color.red);
        delButton.setForeground(Color.white);
        clearButton.setFocusable(false);
        add(delButton);

        divButton.setBounds(150,170,60,40);
        divButton.setFont(new Font("Arial",Font.BOLD,20));
        divButton.setBackground(Color.orange);
        divButton.setFocusable(false);
        add(divButton);

        mulButton.setBounds(220,170,60,40);
        mulButton.setFont(new Font("Arial",Font.BOLD,20));
        mulButton.setBackground(Color.orange);
        mulButton.setFocusable(false);
        add(mulButton);

        sevenButton.setBounds(10,230,60,40);
        sevenButton.setFont(new Font("Arial",Font.BOLD,20));
        sevenButton.setFocusable(false);
        add(sevenButton);

        eightButton.setBounds(80,230,60,40);
        eightButton.setFont(new Font("Arial",Font.BOLD,20));
        eightButton.setFocusable(false);
        add(eightButton);

        nineButton.setBounds(150,230,60,40);
        nineButton.setFont(new Font("Arial",Font.BOLD,20));
        nineButton.setFocusable(false);
        add(nineButton);

        minusButton.setBounds(220,230,60,40);
        minusButton.setFont(new Font("Arial",Font.BOLD,20));
        minusButton.setBackground(Color.orange);
        minusButton.setFocusable(false);
        add(minusButton);

        fourButton.setBounds(10,290,60,40);
        fourButton.setFont(new Font("Arial",Font.BOLD,20));
        fourButton.setFocusable(false);
        add(fourButton);

        fiveButton.setBounds(80,290,60,40);
        fiveButton.setFont(new Font("Arial",Font.BOLD,20));
        fiveButton.setFocusable(false);
        add(fiveButton);

        sixButton.setBounds(150,290,60,40);
        sixButton.setFont(new Font("Arial",Font.BOLD,20));
        sixButton.setFocusable(false);
        add(sixButton);

        plusButton.setBounds(220,290,60,40);
        plusButton.setFont(new Font("Arial",Font.BOLD,20));
        plusButton.setBackground(Color.orange);
        plusButton.setFocusable(false);
        add(plusButton);

        oneButton.setBounds(10,350,60,40);
        oneButton.setFont(new Font("Arial",Font.BOLD,20));
        oneButton.setFocusable(false);
        add(oneButton);

        twoButton.setBounds(80,350,60,40);
        twoButton.setFont(new Font("Arial",Font.BOLD,20));
        twoButton.setFocusable(false);
        add(twoButton);

        threeButton.setBounds(150,350,60,40);
        threeButton.setFont(new Font("Arial",Font.BOLD,20));
        threeButton.setFocusable(false);
        add(threeButton);

        equalsButton.setBounds(220,350,60,100);
        equalsButton.setFont(new Font("Arial",Font.BOLD,20));
        equalsButton.setBackground(Color.orange);
        equalsButton.setFocusable(false);
        add(equalsButton);

        zeroButton.setBounds(10,410,130,40);
        zeroButton.setFont(new Font("Arial",Font.BOLD,20));
        zeroButton.setFocusable(false);
        add(zeroButton);

        dotButton.setBounds(150,410,60,40);
        dotButton.setFont(new Font("Arial",Font.BOLD,20));
        dotButton.setFocusable(false);
        add(dotButton);

    }

    public void buttonActionListener(){

        onButton.addActionListener(this);
        offButton.addActionListener(this);
        oneButton.addActionListener(this);
        twoButton.addActionListener(this);
        threeButton.addActionListener(this);
        fourButton.addActionListener(this);
        fiveButton.addActionListener(this);
        sixButton.addActionListener(this);
        sevenButton.addActionListener(this);
        eightButton.addActionListener(this);
        nineButton.addActionListener(this);
        zeroButton.addActionListener(this);
        dotButton.addActionListener(this);
        equalsButton.addActionListener(this);
        plusButton.addActionListener(this);
        minusButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);
        clearButton.addActionListener(this);
        delButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae){

        Object source = ae.getSource();

        if(source == onButton){
            enable();
        }
        else if(source == offButton){
            disable();
            textField.setText("");
            label.setText("");
        }
        else if(source == clearButton){
            label.setText("");
            textField.setText("");
        }
        else if (source == delButton){
             int len = textField.getText().length();
             int val = len - 1;
             if(len > 0){
                 StringBuilder del = new StringBuilder(textField.getText());
                 del.deleteCharAt(val);
                 textField.setText(del.toString());
             }
             else {
                 label.setText("");
                 textField.setText("");
             }
        }
        else if (source == zeroButton){
            if(textField.getText().equals("0")){
                return;
            }
            else{
                textField.setText(textField.getText() + "0");
            }
        }
        else if (source == oneButton){
            textField.setText(textField.getText() + "1");
        }
        else if(source == twoButton){
            textField.setText(textField.getText() + "2");
        }
        else if(source == threeButton){
            textField.setText(textField.getText() + "3");
        }
        else if(source == fourButton){
            textField.setText(textField.getText() + "4");
        }
        else if(source == fiveButton){
            textField.setText(textField.getText() + "5");
        }
        else if(source == sixButton){
            textField.setText(textField.getText() + "6");
        }
        else if(source == sevenButton){
            textField.setText(textField.getText() + "7");
        }
        else if(source == eightButton){
            textField.setText(textField.getText() + "8");
        }
        else if(source == nineButton){
            textField.setText(textField.getText() + "9");
        }
        else if(source == dotButton){
            if(textField.getText().isEmpty()){
                textField.setText("0.");
            }
            else if(textField.getText().contains(".")){
                return;
            }
            else{
                textField.setText(textField.getText() + ".");
            }
        }
        else if(source == plusButton){
            if(textField.getText().isEmpty()){
                return;
            }
            else{
                String str = textField.getText();
                num1 = Double.parseDouble(textField.getText());
                cal="+";
                textField.setText("");
                label.setText(str + " + ");
            }
        }
        else if(source == minusButton){
            if(textField.getText().isEmpty()){
                return;
            }
            else{
                String str = textField.getText();
                num1 = Double.parseDouble(textField.getText());
                cal="-";
                textField.setText("");
                label.setText(str + " - ");
            }
        }
        else if(source == mulButton){
            if(textField.getText().isEmpty()){
                return;
            }
            else{
                String str = textField.getText();
                num1 = Double.parseDouble(textField.getText());
                cal="*";
                textField.setText("");
                label.setText(str + " * ");
            }
        }
        else if(source == divButton){
            if(textField.getText().isEmpty()){
                return;
            }
            else{
                String str = textField.getText();
                num1 = Double.parseDouble(textField.getText());
                cal="/";
                textField.setText("");
                label.setText(str + " / ");
            }
        }
        else if(source == equalsButton){
            num2 = Double.parseDouble(textField.getText());
            switch(cal){
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num1 / num2;
                    break;
            }
            if (Double.toString(result).endsWith(".0")){
                textField.setText(Double.toString(result).replace(".0",""));
            }
            else{
                textField.setText(Double.toString(result));
            }
            label.setText("");
            num1=result;
        }

    }


    public void enable(){
        onButton.setEnabled(false);
        offButton.setEnabled(true);
        label.setEnabled(true);
        oneButton.setEnabled(true);
        twoButton.setEnabled(true);
        threeButton.setEnabled(true);
        fourButton.setEnabled(true);
        fiveButton.setEnabled(true);
        sixButton.setEnabled(true);
        sevenButton.setEnabled(true);
        eightButton.setEnabled(true);
        nineButton.setEnabled(true);
        zeroButton.setEnabled(true);
        dotButton.setEnabled(true);
        equalsButton.setEnabled(true);
        plusButton.setEnabled(true);
        minusButton.setEnabled(true);
        mulButton.setEnabled(true);
        divButton.setEnabled(true);
        clearButton.setEnabled(true);
        delButton.setEnabled(true);

    }

    public void disable(){
        onButton.setEnabled(true);
        offButton.setEnabled(false);
        label.setEnabled(false);
        oneButton.setEnabled(false);
        twoButton.setEnabled(false);
        threeButton.setEnabled(false);
        fourButton.setEnabled(false);
        fiveButton.setEnabled(false);
        sixButton.setEnabled(false);
        sevenButton.setEnabled(false);
        eightButton.setEnabled(false);
        nineButton.setEnabled(false);
        zeroButton.setEnabled(false);
        dotButton.setEnabled(false);
        equalsButton.setEnabled(false);
        plusButton.setEnabled(false);
        minusButton.setEnabled(false);
        mulButton.setEnabled(false);
        divButton.setEnabled(false);
        clearButton.setEnabled(false);
        delButton.setEnabled(false);

    }
}



package com.lab5;
import javax.swing.*;
import java.awt.*;
import java.util.Locale;


public class CalculatorApp extends JFrame {
 private final JTextField display=new JTextField("0");
 private final DefaultListModel<String> historyModel=new DefaultListModel<>();
 private double saved; private String op=""; private boolean fresh=true;
 public CalculatorApp(){
  super("Dragon Ball Z - Capsule Calculator"); setDefaultCloseOperation(EXIT_ON_CLOSE);
  setSize(850,590); setMinimumSize(new Dimension(700,500)); setLocationRelativeTo(null);
  getContentPane().setBackground(new Color(20,35,70)); setLayout(new BorderLayout(10,10));
  add(new Header(),BorderLayout.NORTH);
  display.setEditable(false); display.setHorizontalAlignment(SwingConstants.RIGHT);
  display.setFont(new Font("Monospaced",Font.BOLD,34)); display.setForeground(new Color(25,35,65));
  display.setBackground(new Color(255,248,220)); display.setBorder(BorderFactory.createLineBorder(new Color(255,170,30),3));
  JPanel keys=new JPanel(new GridLayout(5,4,8,8)); keys.setOpaque(false);
  String[] labels={"7","8","9","÷","4","5","6","×","1","2","3","−","0",".","C","+","⌫","±","%","="};
  for(String label:labels){ JButton b=new JButton(label); b.setFont(new Font("Arial",Font.BOLD,21)); b.setForeground(Color.WHITE);
   b.setBackground("÷×−+".contains(label)?new Color(35,105,190):label.equals("=")?new Color(225,95,20):label.equals("C")||label.equals("⌫")?new Color(150,45,35):new Color(45,65,105));
   b.setFocusPainted(false); b.setBorder(BorderFactory.createLineBorder(new Color(255,190,65),2));
   b.addActionListener(e->{Color old=b.getBackground();b.setBackground(new Color(255,210,65));Timer t=new Timer(130,a->{b.setBackground(old);((Timer)a.getSource()).stop();});t.setRepeats(false);t.start();press(label);}); keys.add(b);
  }
  JPanel left=new JPanel(new BorderLayout(8,10));left.setOpaque(false);left.setBorder(BorderFactory.createEmptyBorder(0,12,12,0));left.add(display,BorderLayout.NORTH);left.add(keys);
  JList<String> history=new JList<>(historyModel);history.setFont(new Font("Arial",Font.PLAIN,13));history.setBackground(new Color(255,248,225));
  JScrollPane scroll=new JScrollPane(history);scroll.setPreferredSize(new Dimension(245,0));scroll.setBorder(BorderFactory.createTitledBorder("Calculation History"));
  add(left,BorderLayout.CENTER);add(scroll,BorderLayout.EAST);
  JLabel foot=new JLabel("Train your mind like a Saiyan",SwingConstants.CENTER);foot.setForeground(new Color(255,220,140));add(foot,BorderLayout.SOUTH);
 }
 private void press(String k){
  try{
   if(k.matches("[0-9]")||k.equals(".")){if(fresh){display.setText(k.equals(".")?"0.":k);fresh=false;}else if(!(k.equals(".")&&display.getText().contains(".")))display.setText(display.getText().equals("0")&&!k.equals(".")?k:display.getText()+k);return;}
   switch(k){
    case "C"->{display.setText("0");saved=0;op="";fresh=true;}
    case "⌫"->{String s=display.getText();display.setText(s.length()<2?"0":s.substring(0,s.length()-1));}
    case "±"->display.setText(fmt(-Double.parseDouble(display.getText())));
    case "%"->display.setText(fmt(Double.parseDouble(display.getText())/100));
    case "+","−","×","÷"->{saved=Double.parseDouble(display.getText());op=k;fresh=true;}
    case "="->calculate();
   }
  }catch(NumberFormatException ex){display.setText("Error");op="";fresh=true;}
 }
 private void calculate(){
  if(op.isEmpty())return;double b=Double.parseDouble(display.getText()),r;
  switch(op){case "+"->r=saved+b;case "−"->r=saved-b;case "×"->r=saved*b;case "÷"->{if(b==0){display.setText("Cannot divide by 0");op="";fresh=true;return;}r=saved/b;}default->{return;}}
  String line=fmt(saved)+" "+op+" "+fmt(b)+" = "+fmt(r);display.setText(fmt(r));historyModel.insertElementAt(line,0);op="";fresh=true;
 }
 private String fmt(double n){if(Double.isFinite(n)&&n==Math.rint(n)&&Math.abs(n)<1e15)return Long.toString((long)n);return String.format(Locale.US,"%.8f",n).replaceAll("0+$","").replaceAll("\\.$","");}
 private static class Header extends JPanel{
  Header(){setPreferredSize(new Dimension(600,100));}
  protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D x=(Graphics2D)g.create();x.setPaint(new GradientPaint(0,0,new Color(240,90,15),0,getHeight(),new Color(255,210,65)));x.fillRect(0,0,getWidth(),getHeight());
   x.setColor(new Color(40,35,65));x.setFont(new Font("Arial",Font.BOLD,28));x.drawString("DRAGON BALL Z",22,40);x.setFont(new Font("Arial",Font.BOLD,17));x.drawString("CAPSULE CALCULATOR",24,70);
   for(int i=0;i<7;i++){int px=getWidth()-230+(i%4)*48,py=12+(i/4)*42;x.setColor(new Color(255,140,20));x.fillOval(px,py,34,34);x.setColor(Color.WHITE);x.drawOval(px,py,34,34);x.setColor(new Color(175,25,25));x.setFont(new Font("Arial",Font.BOLD,10));x.drawString("★".repeat(i%3+1),px+7,py+21);}x.dispose();
  }
 }
 public static void main(String[] args){SwingUtilities.invokeLater(()->new CalculatorApp().setVisible(true));}
}

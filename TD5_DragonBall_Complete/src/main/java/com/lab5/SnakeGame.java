package com.lab5;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.List;


public class SnakeGame extends JFrame {
 public SnakeGame(){super("Dragon Ball Z - Collect the Dragon Balls");setDefaultCloseOperation(EXIT_ON_CLOSE);setResizable(false);add(new Board());pack();setLocationRelativeTo(null);}
 private static class Board extends JPanel implements ActionListener,KeyListener{
  static final int CELL=24,COLS=25,ROWS=22;
  LinkedList<Point> snake=new LinkedList<>();List<Point> rocks=new ArrayList<>();Random random=new Random();
  javax.swing.Timer timer=new javax.swing.Timer(145,this);Path scorePath=Paths.get(System.getProperty("user.home"),".dragonball_snake_highscore.txt");
  Point ball;int dx=1,dy=0,score=0,high=0,level=1;boolean over=false,paused=false;String status="Collect Dragon Balls!";
  Board(){setPreferredSize(new Dimension(COLS*CELL,ROWS*CELL));setBackground(new Color(18,30,58));setFocusable(true);addKeyListener(this);high=loadHigh();resetSnake();spawn();timer.start();}
  void resetSnake(){snake.clear();snake.add(new Point(7,10));snake.add(new Point(6,10));snake.add(new Point(5,10));rocks.clear();}
  int loadHigh(){try{return Integer.parseInt(Files.readString(scorePath).trim());}catch(Exception e){return 0;}}
  void saveHigh(){try{Files.writeString(scorePath,Integer.toString(high));}catch(IOException ignored){}}
  void beep(){try{Toolkit.getDefaultToolkit().beep();}catch(Exception ignored){}}
  void spawn(){do{ball=new Point(random.nextInt(COLS),random.nextInt(ROWS));}while(snake.contains(ball)||rocks.contains(ball));}
  void setLevelRocks(){rocks.clear();if(level>=2){rocks.add(new Point(12,5));rocks.add(new Point(12,6));rocks.add(new Point(12,15));rocks.add(new Point(12,16));}if(level>=3){rocks.add(new Point(5,10));rocks.add(new Point(19,10));rocks.add(new Point(5,11));rocks.add(new Point(19,11));}}
  public void actionPerformed(ActionEvent e){
   if(over||paused)return;Point h=new Point(snake.getFirst().x+dx,snake.getFirst().y+dy);
   if(h.x<0||h.x>=COLS||h.y<0||h.y>=ROWS||(snake.contains(h)&&!h.equals(snake.getLast()))||rocks.contains(h)){over=true;status="GAME OVER - press R";timer.stop();beep();repaint();return;}
   snake.addFirst(h);if(h.equals(ball)){score+=10;beep();if(score>high){high=score;saveHigh();}int next=score/50+1;if(next>level){level=next;setLevelRocks();timer.setDelay(Math.max(65,145-(level-1)*18));status="LEVEL "+level+"! Speed increased!";beep();}else status="Dragon Ball collected +10";spawn();}else snake.removeLast();repaint();
  }
  protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D a=(Graphics2D)g.create();a.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
   a.setColor(new Color(30,50,85));for(int x=0;x<getWidth();x+=CELL)for(int y=0;y<getHeight();y+=CELL)a.drawRect(x,y,CELL,CELL);
   a.setColor(new Color(255,235,180));a.setFont(new Font("Arial",Font.BOLD,15));a.drawString("SCORE "+score+"     LEVEL "+level+"     HIGH SCORE "+high,10,19);
   for(Point p:rocks){int x=p.x*CELL,y=p.y*CELL;a.setColor(new Color(100,105,125));a.fillRoundRect(x+2,y+2,CELL-4,CELL-4,7,7);a.setColor(Color.LIGHT_GRAY);a.drawLine(x+6,y+7,x+16,y+15);}
   int bx=ball.x*CELL,by=ball.y*CELL;a.setColor(new Color(255,140,20));a.fillOval(bx+3,by+3,CELL-6,CELL-6);a.setColor(Color.WHITE);a.drawOval(bx+3,by+3,CELL-6,CELL-6);a.setColor(new Color(180,25,25));a.setFont(new Font("Arial",Font.BOLD,10));a.drawString("★",bx+8,by+16);
   for(int i=snake.size()-1;i>=0;i--){Point p=snake.get(i);int x=p.x*CELL,y=p.y*CELL;a.setColor(i==0?new Color(255,160,30,100):new Color(40,135,235,100));a.fillOval(x-2,y-2,CELL+4,CELL+4);a.setColor(i==0?new Color(255,145,25):new Color(45,115,205));a.fillRoundRect(x+2,y+2,CELL-4,CELL-4,9,9);if(i==0){a.setColor(Color.WHITE);a.fillOval(x+7,y+7,4,4);a.fillOval(x+14,y+7,4,4);}}
   a.setColor(new Color(255,225,160));a.setFont(new Font("Arial",Font.PLAIN,12));a.drawString(status+" | Arrows: move | Space: pause | R: restart",8,getHeight()-7);
   if(paused||over){a.setColor(new Color(0,0,0,165));a.fillRect(0,0,getWidth(),getHeight());a.setColor(new Color(255,205,75));a.setFont(new Font("Arial",Font.BOLD,28));String msg=over?"GAME OVER":"PAUSED";a.drawString(msg,(getWidth()-a.getFontMetrics().stringWidth(msg))/2,getHeight()/2);}
   a.dispose();
  }
  void restart(){score=0;level=1;dx=1;dy=0;over=false;paused=false;status="Collect Dragon Balls!";resetSnake();spawn();timer.setDelay(145);timer.start();repaint();}
  public void keyPressed(KeyEvent e){int k=e.getKeyCode();if(k==KeyEvent.VK_R&&over){restart();return;}if(k==KeyEvent.VK_SPACE&&!over){paused=!paused;repaint();return;}if(k==KeyEvent.VK_UP&&dy==0){dx=0;dy=-1;}else if(k==KeyEvent.VK_DOWN&&dy==0){dx=0;dy=1;}else if(k==KeyEvent.VK_LEFT&&dx==0){dx=-1;dy=0;}else if(k==KeyEvent.VK_RIGHT&&dx==0){dx=1;dy=0;}}
  public void keyReleased(KeyEvent e){}public void keyTyped(KeyEvent e){}
 }
 public static void main(String[] args){SwingUtilities.invokeLater(()->new SnakeGame().setVisible(true));}
}

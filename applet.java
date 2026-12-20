import java.awt.*;
import java.applet.*;
import java.util.*;
/*
<applet code="applet" width="500" height="500">
</applet>
*/
public class applet extends Applet
{
 public void paint(Graphics g)
 {
  g.drawString("Jitesh",100,100);
  g.drawOval(70,45,100,100);
  
  Date currentdate = new Date();
  String datetime = currentdate.toString();
  
  Font font = new Font(datetime,5,30);
  g.setFont(font);
  g.drawString("Current date & Time : " + datetime,100,200);
 }
}
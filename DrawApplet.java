//P35 - Applet to draw rectangle and oval
//Steps: 1) extend Applet 2) in paint() call drawRect and drawOval. Not runnable in VS Code.
//File: DrawApplet.java
import java.applet.Applet;
import java.awt.Graphics;

/* <applet code="DrawApplet" width="400" height="200"></applet> */
public class DrawApplet extends Applet {
    public void paint(Graphics g) {
        g.drawRect(50, 50, 120, 70);
        g.drawOval(220, 50, 120, 70);
    }
}

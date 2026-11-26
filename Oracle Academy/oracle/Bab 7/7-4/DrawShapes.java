import java.awt.*;
import java.applet.*;

public class DrawShapes extends Applet {
    Font font;
    Color darkGrayColor;
    Color lightGrayColor;
    Color backgroundColor;

    public void init() {
        font = new Font("Arial", Font.ITALIC, 18);
        darkGrayColor = Color.DARK_GRAY;
        backgroundColor = Color.WHITE;
        lightGrayColor = Color.LIGHT_GRAY;
        setBackground(backgroundColor);
    }

    public void paint(Graphics graph) {
        graph.setFont(font);
        graph.setColor(Color.BLACK);
        graph.drawString("Draw Shapes", 90, 20);
        graph.setColor(lightGrayColor);
        graph.drawRect(120, 120, 120, 120);
        graph.fillRect(115, 115, 90, 90);
        graph.setColor(darkGrayColor);
        graph.fillArc(110, 110, 50, 50, 0, 360);
        graph.setColor(Color.GRAY);
        graph.drawRect(50, 50, 50, 50);
        graph.fillRect(50, 50, 60, 60);
    }
}
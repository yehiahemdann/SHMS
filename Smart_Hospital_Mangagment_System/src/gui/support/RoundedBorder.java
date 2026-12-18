package gui.support;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.border.AbstractBorder;

/** Rounded outline for text fields and combo boxes; turns teal while focused. */
public class RoundedBorder extends AbstractBorder {

    private final Color color;
    private final Color focusColor;
    private final int arc;
    private final int padding;

    public RoundedBorder(Color color, Color focusColor, int arc, int padding) {
        this.color = color;
        this.focusColor = focusColor;
        this.arc = arc;
        this.padding = padding;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(c.hasFocus() ? focusColor : color);
        g2.drawRoundRect(x, y, w - 1, h - 1, arc, arc);
        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(padding / 2 + 2, padding, padding / 2 + 2, padding);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        Insets i = getBorderInsets(c);
        insets.set(i.top, i.left, i.bottom, i.right);
        return insets;
    }
}

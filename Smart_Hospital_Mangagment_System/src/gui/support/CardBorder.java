package gui.support;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.border.AbstractBorder;

/**
 * Draws a white rounded card with a soft shadow behind a panel.
 * Any JPanel whose background is white in the form becomes a card.
 */
public class CardBorder extends AbstractBorder {

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(14, 79, 74, 10));
        g2.fillRoundRect(x + 1, y + 2, w - 2, h - 2, 18, 18);
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(x, y, w - 1, h - 2, 16, 16);
        g2.setColor(Theme.LINE);
        g2.drawRoundRect(x, y, w - 1, h - 3, 16, 16);
        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(0, 0, 0, 0);
    }
}

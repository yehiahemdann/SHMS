package gui.support;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.AbstractButton;
import javax.swing.ButtonModel;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicButtonUI;

/** Paints a JButton as a rounded, flat button in the colour chosen in the form. */
public class RoundedButtonUI extends BasicButtonUI {

    private final boolean navigation;

    public RoundedButtonUI(boolean navigation) {
        this.navigation = navigation;
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        AbstractButton b = (AbstractButton) c;
        ButtonModel m = b.getModel();
        Color fill = b.getBackground();
        if (navigation) {
            boolean active = Boolean.TRUE.equals(b.getClientProperty("nav.active"));
            fill = active ? Theme.SIDEBAR_ACTIVE : (m.isRollover() ? new Color(20, 95, 89) : null);
        } else if (!b.isEnabled()) {
            fill = new Color(226, 232, 231);
        } else if (m.isPressed()) {
            fill = shade(fill, 0.85f);
        } else if (m.isRollover()) {
            fill = shade(fill, 0.93f);
        }
        if (fill != null) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            int inset = navigation ? 2 : 0;
            g2.fillRoundRect(0, inset, c.getWidth(), c.getHeight() - 2 * inset, 12, 12);
            if (Color.WHITE.equals(b.getBackground()) && !navigation) {
                g2.setColor(Theme.LINE);
                g2.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 12, 12);
            }
            g2.dispose();
        }
        ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        super.paint(g, c);
    }

    @Override
    protected void paintText(Graphics g, AbstractButton b, java.awt.Rectangle r, String text) {
        if (!b.isEnabled()) {
            g.setColor(new Color(150, 162, 160));
            g.setFont(b.getFont());
            java.awt.FontMetrics fm = g.getFontMetrics();
            g.drawString(text, r.x, r.y + fm.getAscent());
            return;
        }
        if (navigation && Boolean.TRUE.equals(b.getClientProperty("nav.active"))) {
            b.setForeground(Color.WHITE);
        } else if (navigation) {
            b.setForeground(Theme.SIDEBAR_TEXT);
        }
        super.paintText(g, b, r, text);
    }

    private static Color shade(Color c, float f) {
        return new Color(Math.round(c.getRed() * f), Math.round(c.getGreen() * f), Math.round(c.getBlue() * f));
    }
}

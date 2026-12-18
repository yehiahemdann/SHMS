package gui.support;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Default cell renderer: padding, light zebra rows, and a coloured "pill"
 * for status words such as BOOKED, WAITING, PAID or LOW.
 */
public class StatusCellRenderer extends DefaultTableCellRenderer {

    private static final Map<String, Color> COLORS = new HashMap<>();

    static {
        put(new Color(37, 117, 204), "BOOKED", "CALLED");
        put(new Color(124, 77, 190), "CHECKED_IN", "IN_CONSULTATION");
        put(Theme.WARNING, "IN_PROGRESS", "WAITING", "PARTIALLY_PAID", "PARTIAL", "PRIORITY");
        put(Theme.SUCCESS, "COMPLETED", "PAID", "OK", "ACTIVE", "DISPENSED");
        put(Theme.DANGER, "CANCELLED", "UNPAID", "LOW", "OUT", "PENDING");
        put(new Color(130, 140, 139), "NO_SHOW", "SKIPPED", "INACTIVE");
    }

    private static void put(Color c, String... words) {
        for (String w : words) {
            COLORS.put(w, c);
        }
    }

    private Color pill;

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean selected,
            boolean focus, int row, int column) {
        super.getTableCellRendererComponent(table, value, selected, false, row, column);
        setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        String text = value == null ? "" : value.toString();
        pill = COLORS.get(text);
        setFont(table.getFont().deriveFont(pill != null ? Font.BOLD : Font.PLAIN, pill != null ? 11f : 13f));
        if (pill != null) {
            setForeground(pill);
            setText(text.replace('_', ' '));
        } else {
            setForeground(Theme.TEXT);
        }
        if (!selected) {
            setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 252, 251));
        }
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (pill != null) {
            g.setColor(getBackground());
            g.fillRect(0, 0, getWidth(), getHeight());
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = g2.getFontMetrics(getFont()).stringWidth(getText()) + 18;
            g2.setColor(new Color(pill.getRed(), pill.getGreen(), pill.getBlue(), 30));
            g2.fillRoundRect(4, (getHeight() - 22) / 2, w, 22, 22, 22);
            g2.dispose();
            setOpaque(false);
            super.paintComponent(g);
            setOpaque(true);
        } else {
            super.paintComponent(g);
        }
    }
}

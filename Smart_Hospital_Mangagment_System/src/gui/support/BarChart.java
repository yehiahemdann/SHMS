package gui.support;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComponent;

/** Small bar chart used on the dashboard (appointments per day). */
public class BarChart extends JComponent {

    private final List<String> labels = new ArrayList<>();
    private final List<Integer> values = new ArrayList<>();

    public void setData(List<String> newLabels, List<Integer> newValues) {
        labels.clear();
        values.clear();
        labels.addAll(newLabels);
        values.addAll(newValues);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int n = values.size();
        if (n == 0) {
            g2.dispose();
            return;
        }
        int max = 1;
        for (int v : values) {
            max = Math.max(max, v);
        }
        int bottom = getHeight() - 26, top = 18;
        int slot = getWidth() / n;
        int barW = Math.min(36, slot - 16);
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        FontMetrics fm = g2.getFontMetrics();
        g2.setColor(Theme.LINE);
        g2.drawLine(0, bottom, getWidth(), bottom);
        for (int i = 0; i < n; i++) {
            int v = values.get(i);
            int h = (int) Math.round((bottom - top) * (v / (double) max));
            int x = i * slot + (slot - barW) / 2;
            g2.setColor(i == n - 1 ? Theme.PRIMARY : new Color(158, 214, 206));
            g2.fillRoundRect(x, bottom - h, barW, Math.max(h, 2), 8, 8);
            g2.setColor(Theme.MUTED);
            String l = labels.get(i);
            g2.drawString(l, i * slot + (slot - fm.stringWidth(l)) / 2, bottom + 17);
            if (v > 0) {
                g2.setColor(Theme.TEXT);
                String s = String.valueOf(v);
                g2.drawString(s, i * slot + (slot - fm.stringWidth(s)) / 2, bottom - h - 5);
            }
        }
        g2.dispose();
    }
}

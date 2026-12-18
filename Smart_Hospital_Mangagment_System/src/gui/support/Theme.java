package gui.support;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.metal.DefaultMetalTheme;
import javax.swing.plaf.metal.MetalLookAndFeel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.text.JTextComponent;

/**
 * "Medical teal" look for the whole application.
 * The forms only set plain colours in the NetBeans Properties window; apply()
 * turns those colours into rounded buttons, cards and fields, so changing a
 * colour in the Design view still changes the running program.
 */
public final class Theme {

    public static final Color BACKGROUND = new Color(242, 247, 246);
    public static final Color SIDEBAR = new Color(14, 79, 74);
    public static final Color SIDEBAR_ACTIVE = new Color(26, 112, 104);
    public static final Color SIDEBAR_TEXT = new Color(200, 230, 225);
    public static final Color PRIMARY = new Color(15, 148, 136);
    public static final Color PRIMARY_LIGHT = new Color(230, 245, 242);
    public static final Color TEXT = new Color(30, 43, 42);
    public static final Color MUTED = new Color(107, 127, 124);
    public static final Color LINE = new Color(220, 231, 229);
    public static final Color SUCCESS = new Color(46, 158, 91);
    public static final Color WARNING = new Color(227, 155, 45);
    public static final Color DANGER = new Color(220, 76, 76);
    public static final Color CARD = Color.WHITE;

    private Theme() {
    }

    /** Called once, before the first window opens. */
    public static void install() {
        try {
            System.setProperty("swing.boldMetal", "false");
            MetalLookAndFeel.setCurrentTheme(new DefaultMetalTheme());
            UIManager.setLookAndFeel(new MetalLookAndFeel());
        } catch (Exception e) {
            // keep the default look and feel; the program still works
        }
        Font base = new Font("Segoe UI", Font.PLAIN, 13);
        for (Object key : UIManager.getLookAndFeelDefaults().keySet().toArray()) {
            if (key.toString().endsWith(".font")) {
                UIManager.put(key, new FontUIResource(base));
            }
        }
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("OptionPane.background", Color.WHITE);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Table.selectionBackground", new Color(206, 236, 231));
        UIManager.put("Table.selectionForeground", TEXT);
        UIManager.put("ScrollBar.width", 12);
        UIManager.put("ToolTip.background", Color.WHITE);
        UIManager.put("ToolTip.border", BorderFactory.createLineBorder(LINE));
        UIManager.put("ComboBox.selectionBackground", PRIMARY_LIGHT);
        UIManager.put("ComboBox.selectionForeground", TEXT);
        UIManager.put("CheckBox.background", CARD);
    }

    /** Styles every component inside root according to the colours set in the form. */
    public static void apply(Container root) {
        for (Component c : root.getComponents()) {
            style(c);
            if (c instanceof Container && !(c instanceof JComboBox)) {
                apply((Container) c);
            }
        }
    }

    private static void style(Component c) {
        if (c instanceof JButton) {
            JButton b = (JButton) c;
            b.setUI(new RoundedButtonUI(SIDEBAR.equals(b.getBackground())));
            b.setFocusPainted(false);
            b.setContentAreaFilled(false);
            b.setOpaque(false);
            int side = b.getText() != null && b.getText().length() <= 2 ? 4 : 16;
            b.setBorder(BorderFactory.createEmptyBorder(8, side, 8, side));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        } else if (c instanceof JComboBox) {
            JComboBox<?> box = (JComboBox<?>) c;
            box.setUI(new FlatComboBoxUI());
            box.setBackground(Color.WHITE);
            box.setForeground(TEXT);
            box.setBorder(new RoundedBorder(LINE, PRIMARY, 10, 2));
        } else if (c instanceof JTextArea) {
            JTextArea area = (JTextArea) c;
            area.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
            area.setForeground(TEXT);
        } else if (c instanceof JTextComponent) {
            JTextComponent t = (JTextComponent) c;
            t.setBorder(new RoundedBorder(LINE, PRIMARY, 10, 8));
            t.setForeground(TEXT);
            t.setCaretColor(PRIMARY);
            t.setSelectionColor(new Color(190, 230, 224));
            if (!t.isEditable()) {
                t.setBackground(new Color(246, 249, 248));
            }
        } else if (c instanceof JCheckBox) {
            JCheckBox box = (JCheckBox) c;
            box.setOpaque(false);
            box.setFocusPainted(false);
        } else if (c instanceof JTable) {
            styleTable((JTable) c);
        } else if (c instanceof JScrollPane) {
            JScrollPane s = (JScrollPane) c;
            boolean inCard = s.getParent() != null && CARD.equals(s.getParent().getBackground())
                    && s.getViewport().getView() instanceof JTable;
            s.setBorder(inCard ? BorderFactory.createEmptyBorder()
                    : new RoundedBorder(LINE, PRIMARY, 10, 1));
            s.getViewport().setBackground(Color.WHITE);
            s.getVerticalScrollBar().setUI(new FlatScrollBarUI());
            s.getHorizontalScrollBar().setUI(new FlatScrollBarUI());
            s.getVerticalScrollBar().setUnitIncrement(16);
        } else if (c instanceof JPanel && CARD.equals(c.getBackground())
                && c.getParent() != null && !CARD.equals(c.getParent().getBackground())) {
            JPanel p = (JPanel) c;
            p.setOpaque(false);
            p.setBorder(new CardBorder());
        }
    }

    private static void styleTable(JTable t) {
        t.setRowHeight(34);
        t.setShowGrid(false);
        t.setIntercellSpacing(new java.awt.Dimension(0, 0));
        t.setFillsViewportHeight(true);
        t.setForeground(TEXT);
        t.setAutoCreateRowSorter(true);
        t.getTableHeader().setReorderingAllowed(false);
        t.getTableHeader().setPreferredSize(new java.awt.Dimension(10, 36));
        DefaultTableCellRenderer header = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean selected,
                    boolean focus, int row, int column) {
                super.getTableCellRendererComponent(table, value, false, false, row, column);
                setBackground(new Color(236, 244, 242));
                setForeground(MUTED);
                setFont(new Font("Segoe UI", Font.BOLD, 12));
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, LINE),
                        BorderFactory.createEmptyBorder(0, 10, 0, 10)));
                return this;
            }
        };
        t.getTableHeader().setDefaultRenderer(header);
        t.setDefaultRenderer(Object.class, new StatusCellRenderer());
    }

    /** Large number on a dashboard card. */
    public static void metric(javax.swing.JLabel label, Color color) {
        label.setForeground(color);
    }
}

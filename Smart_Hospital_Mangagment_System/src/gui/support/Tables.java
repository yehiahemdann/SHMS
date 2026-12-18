package gui.support;

import java.util.List;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Small helpers for the tables designed in the forms. */
public final class Tables {

    private Tables() {
    }

    /** Replaces all rows; the columns stay as designed in the form. */
    public static void fill(JTable table, List<Object[]> rows) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (Object[] row : rows) {
            model.addRow(row);
        }
    }

    /** Value of the given column in the selected row, or null when nothing is selected. */
    public static String selected(JTable table, int column) {
        int view = table.getSelectedRow();
        if (view < 0) {
            return null;
        }
        Object v = table.getModel().getValueAt(table.convertRowIndexToModel(view), column);
        return v == null ? null : v.toString();
    }

    /** Hides rows that do not contain the text (in any column). */
    public static void filter(JTable table, String text) {
        @SuppressWarnings("unchecked")
        TableRowSorter<DefaultTableModel> sorter = table.getRowSorter() instanceof TableRowSorter
                ? (TableRowSorter<DefaultTableModel>) table.getRowSorter()
                : new TableRowSorter<>((DefaultTableModel) table.getModel());
        table.setRowSorter(sorter);
        sorter.setRowFilter(text == null || text.isBlank() ? null
                : RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text.trim())));
    }

    public static void widths(JTable table, int... widths) {
        for (int i = 0; i < widths.length && i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }
}

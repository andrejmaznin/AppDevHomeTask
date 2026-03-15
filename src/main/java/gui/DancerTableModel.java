package gui;

import logic.Dancer;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class DancerTableModel extends AbstractTableModel {
    private final String[] columnNames = {"Имя", "Стиль"};
    private List<Dancer> dancers;

    public DancerTableModel(List<Dancer> dancers) {
        this.dancers = dancers;
    }

    public void setDancers(List<Dancer> dancers) {
        this.dancers = dancers;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return dancers.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnNames[col];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Dancer dancer = dancers.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> dancer.getName();
            case 1 -> dancer.getStyle();
            default -> null;
        };
    }
}

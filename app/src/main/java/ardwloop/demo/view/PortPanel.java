/*
 * Copyright 2024 Laurent Schall
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package ardwloop.demo.view;

import ardwloop.demo.model.CustomSelector;
import org.llschall.ardwloop.serial.ArdwPortDescriptor;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

class PortPanel extends JPanel {

    PortPanel(int baud) {

        CustomSelector selector = new CustomSelector();

        List<ArdwPortDescriptor> ports = selector.list();

        DemoTableModel model = new DemoTableModel();
        int selection = -1;

        for (int i = 0; i < ports.size(); i++) {
            var port = ports.get(i);
            boolean select = selector.select(port);
            model.addRow(new Object[]{select, port.getName(), port.getDescription(), port.getSystemName()});
            if (select && selection == -1) {
                selection = i;
            }
        }

        JLabel baudLbl = new JLabel();
        baudLbl.setText("Baud: " + baud);

        JTable table = new JTable(model);

        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(Color.CYAN);
        table.setDefaultRenderer(Object.class, new DemoCellRenderer(selection));

        JScrollPane pane = new JScrollPane(table);

        setLayout(new BorderLayout());
        add(pane, BorderLayout.CENTER);
        add(baudLbl, BorderLayout.SOUTH);
    }
}

class DemoTableModel extends DefaultTableModel {

    final String[] colums = {"Valid", "Name", "Description", "System Name"};

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    @Override
    public int getColumnCount() {
        return colums.length;
    }

    @Override
    public String getColumnName(int column) {
        return colums[column];
    }
}

class DemoCellRenderer extends DefaultTableCellRenderer {

    final int selected;

    public DemoCellRenderer(int selected) {
        this.selected = selected;
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus, int row, int column) {
        JLabel label = new JLabel(value.toString());

        if (row == selected) {
            label.setBackground(Color.CYAN);
            label.setOpaque(true);
        }
        return label;
    }
}
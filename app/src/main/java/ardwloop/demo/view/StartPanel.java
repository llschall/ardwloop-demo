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

import ardwloop.demo.controller.DemoCommands;
import ardwloop.demo.controller.DemoController;

import javax.swing.*;
import java.awt.*;

class StartPanel extends JPanel {

    final JLabel portLbl;
    final JLabel connectionLbl;

    StartPanel(DemoController controller) {

        String notStarted = "Not started";

        JPanel northPnl = new LinePanel(controller, DemoCommands.START);

        portLbl = new JLabel();
        portLbl.setText(notStarted);

        connectionLbl = new JLabel();
        connectionLbl.setText(notStarted);

        JPanel centerPnl = new JPanel(new FlowLayout());
        centerPnl.add(portLbl);
        centerPnl.add(connectionLbl);

        setLayout(new BorderLayout());
        add(northPnl, BorderLayout.NORTH);
        add(centerPnl, BorderLayout.CENTER);

        northPnl.setOpaque(false);
        centerPnl.setOpaque(false);
    }

    void refresh(String port, boolean isConnected) {

        portLbl.setText("Port: " + port);

        setBackground(isConnected ? Color.GREEN : Color.LIGHT_GRAY);
    }
}
